package np_mods.snr_engineering.data.mana;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.registry.ModAttributes;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ManaData {
    private static final Double CORRECT_ELEMENT_BONUS = 0.5, WRONG_ELEMENT_PENALTY = 2.0;

    private final EntityDataSaver owner;

    private final double allMaxMana;
    private final ManaType regularMana;
    private final HashMap<Element, ManaType> elementalMana = new HashMap<>();

    public ManaData(EntityDataSaver player) {
        this.owner = player;

        NbtCompound nbt = player.getPersistentData();

        double regularMana = Double.isNaN(nbt.getDouble("mana")) ? 0 : nbt.getDouble("mana");
        double regularMaxMana = 0;
        allMaxMana = getAttribute(player, ModAttributes.GENERIC_MAX_MANA);

        for (Element element : Elements.getElements()) {
            double elementMana = Double.isNaN(nbt.getDouble("mana." + element.getId())) ? 0 : nbt.getDouble("mana." + element.getId());
            double elementMaxMana = getAttribute(player, ModAttributes.getElementalAttribute(element));
            if (elementMana > elementMaxMana) elementMana = elementMaxMana;
            elementalMana.put(element, new ManaType(elementMana, elementMaxMana));
        }

        double sumMaxElementalMana = elementalMana.values().stream().mapToDouble(t -> t.maxMana).sum();
        if (sumMaxElementalMana > allMaxMana) {
            for (Element element : elementalMana.keySet()) {
                elementalMana.computeIfPresent(element, (k, previous) -> new ManaType(previous.mana, previous.maxMana * (allMaxMana / sumMaxElementalMana)));
            }
        } else {
            regularMaxMana = allMaxMana - sumMaxElementalMana;
        }

        if (regularMana > regularMaxMana) regularMana = regularMaxMana;
        this.regularMana = new ManaType(regularMana, regularMaxMana);
    }
    private static double getAttribute(EntityDataSaver player, EntityAttribute attribute) {
        EntityAttributeInstance instance = ((LivingEntity) player).getAttributeInstance(attribute);
        return instance == null ? 1 : instance.getBaseValue();
    }

    public void restoreMana(double amount) {
        List<ManaType> manaTypes = new ArrayList<>(elementalMana.values());
        manaTypes.add(regularMana);

        tryChangeMana(manaTypes, amount);
    }
    public boolean trySpentRegularMana(double amount) {
        if (regularMana.mana >= amount) {
            regularMana.mana -= amount;
            save();
            return true;
        }

        amount -= regularMana.mana;
        regularMana.mana = 0.0;

        return tryChangeMana(elementalMana.values().stream().toList(), -amount);
    }
    public boolean trySpentElementalMana(Element element, Double amount) {
        ManaType thisElementMana = elementalMana.get(element);
        if (thisElementMana == null) throw new RuntimeException("Invalid Element in trySpentElementalMana");

        if (thisElementMana.mana >= amount * CORRECT_ELEMENT_BONUS) {
            thisElementMana.mana -= amount * CORRECT_ELEMENT_BONUS;
            save();
            return true;
        }

        amount -= thisElementMana.mana / CORRECT_ELEMENT_BONUS;
        thisElementMana.mana = 0.0;

        if (regularMana.mana >= amount) {
            regularMana.mana -= amount;
            save();
            return true;
        }

        amount -= regularMana.mana;
        regularMana.mana = 0.0;

        return tryChangeMana(elementalMana.values().stream().toList(), -amount * WRONG_ELEMENT_PENALTY);
    }

    private boolean tryChangeMana(List<ManaType> toChange, Double amount) {
        List<ManaType> remainManaTypes = new ArrayList<>(toChange);
        double remainAmount = amount;
        double remainMaxMana = remainManaTypes.stream().mapToDouble(t -> t.maxMana).sum();
        double tempRemainMaxMana = remainMaxMana;

        while (Math.abs(remainAmount) > 0.000001) {
            List<ManaType> toRemove = new ArrayList<>();
            double remainCoeff = remainAmount / remainMaxMana;
            for (ManaType type : remainManaTypes) {
                double canBeChanged = type.maxMana * remainCoeff;
                double manaDelta = type.maxMana - type.mana;

                if (canBeChanged >= manaDelta) {
                    type.mana = type.maxMana;
                    remainAmount -= manaDelta;
                    remainMaxMana -= type.maxMana;
                    toRemove.add(type);
                } else if (-canBeChanged >= type.mana) {
                    type.mana = 0.0;
                    remainAmount += type.mana;
                    remainMaxMana -= type.maxMana;
                    toRemove.add(type);
                } else {
                    type.mana += canBeChanged;
                    remainAmount -= canBeChanged;
                }
            }
            remainManaTypes.removeAll(toRemove);

            if (remainMaxMana < 0.000001) {
                save();
                return false;
            }
        }

        save();
        return true;
    }

    private void save() {
        NbtCompound nbt = owner.getPersistentData();
        PacketByteBuf buf = PacketByteBufs.create();

        nbt.putDouble("mana", regularMana.mana);
        buf.writeDouble(regularMana.mana);
        for (Element element : Elements.getElements()) {
            nbt.putDouble("mana." + element.getId(), elementalMana.get(element).mana);
            buf.writeDouble(elementalMana.get(element).mana);
        }

        ServerPlayNetworking.send((ServerPlayerEntity) owner, ModPackets.MANA_SYNC_ID, buf);
    }

    public double getAllManaPercentage() {
        return (regularMana.mana + elementalMana.values().stream().mapToDouble(t -> t.mana).sum()) / allMaxMana;
    }
    public HashMap<Element, Double> getElementalManaPercentage() {
        HashMap<Element, Double> map = new HashMap<>();
        elementalMana.forEach((e, t) -> map.put(e, t.mana / allMaxMana));
        return map;
    }
}

class ManaType {
    double mana;
    final double maxMana;

    ManaType (double mana, double maxMana) {
        this.mana = mana;
        this.maxMana = maxMana;
    }
}

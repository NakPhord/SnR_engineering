package np_mods.snr_engineering.data;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.registry.ModAttributes;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

import java.util.*;

public class ManaData {
    private static final double EPS = 0.0000001;
    private static final double CORRECT_ELEMENT_BONUS = 0.5, WRONG_ELEMENT_PENALTY = 2.0;

    private final Entity owner;

    private final double allMaxMana;
    private final ManaType regularMana;
    private final HashMap<Element, ManaType> elementalMana = new HashMap<>();

    public ManaData(Entity owner) {
        this.owner = owner;
        double regularMana = CardinalComponents.getMana(owner, Elements.NO_ELEMENT);
        double regularMaxMana = 0;
        allMaxMana = getAttribute(owner, ModAttributes.GENERIC_MAX_MANA);

        for (Element element : Elements.getElements()) {
            double elementMana = CardinalComponents.getMana(owner, element);
            double elementMaxMana = getAttribute(owner, ModAttributes.getElementalAttribute(element));
            if (elementMana > elementMaxMana) elementMana = elementMaxMana;
            elementalMana.put(element, new ManaType(elementMana, elementMaxMana));
        }
        double sumMaxElementalMana = elementalMana.values().stream().mapToDouble(t -> t.maxMana).sum();
        if (sumMaxElementalMana > allMaxMana) {
            for (Element element : elementalMana.keySet()) {
                elementalMana.computeIfPresent(element, (k, previous)
                        -> new ManaType(Math.min(previous.mana, previous.maxMana * (allMaxMana / sumMaxElementalMana)), previous.maxMana * (allMaxMana / sumMaxElementalMana)));
            }
        } else {
            regularMaxMana = allMaxMana - sumMaxElementalMana;
        }

        if (regularMana > regularMaxMana) regularMana = regularMaxMana;
        this.regularMana = new ManaType(regularMana, regularMaxMana);
    }
    private static double getAttribute(Entity entity, EntityAttribute attribute) {
        if (entity instanceof LivingEntity livingEntity) {
            EntityAttributeInstance instance = livingEntity.getAttributeInstance(attribute);
            return instance == null ? 1 : instance.getValue();
        }
        return 0;
    }

    public void restoreMana(double amount) {
        List<ManaType> manaTypes = new ArrayList<>(elementalMana.values());
        manaTypes.add(regularMana);

        changeMana(manaTypes, amount, 1);
        save();
    }
    public boolean trySpendRegularMana(double amount) {
        amount = -amount;
        amount = changeMana(List.of(regularMana), amount, 1);
        amount = changeMana(elementalMana.values().stream().toList(), amount, 1);
        save();
        return (Math.abs(amount) < EPS);
    }
    public boolean trySpendElementalMana(Element element, double amount) {
        ManaType thisElementMana = elementalMana.get(element);
        if (thisElementMana == null) throw new RuntimeException("Invalid Element in trySpentElementalMana");

        amount = -amount;
        amount = changeMana(List.of(thisElementMana), amount, CORRECT_ELEMENT_BONUS);
        amount = changeMana(List.of(regularMana), amount, 1);
        amount = changeMana(elementalMana.values().stream().toList(), amount, WRONG_ELEMENT_PENALTY);
        save();
        return (Math.abs(amount) < EPS);
    }

    private double changeMana(List<ManaType> toChange, double amount, double coeff) {
        if (Math.abs(amount) < EPS || Math.abs(coeff) < EPS) return 0;

        List<ManaType> remainManaTypes = new ArrayList<>(toChange);
        double remainAmount = amount * coeff;
        double remainMaxMana = remainManaTypes.stream().mapToDouble(t -> t.maxMana).sum();
        double tempRemainMaxMana = remainMaxMana;

        while (Math.abs(remainAmount) > EPS && remainMaxMana > EPS) {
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
        }

        return remainAmount / coeff;
    }

    private void save() {
        CardinalComponents.setMana(owner, Elements.NO_ELEMENT, regularMana.mana);
        for (Element element : Elements.getElements()) {
            CardinalComponents.setMana(owner, element, elementalMana.get(element).mana);
        }
    }

    public double getAllManaPercentage() {
        return (regularMana.mana + elementalMana.values().stream().mapToDouble(t -> t.mana).sum()) / allMaxMana;
    }

    public List<ManaTypeInfo> getNotZeroManaTypes() {
        List<ManaTypeInfo> type = new ArrayList<>();
        elementalMana.forEach((element, manaType) -> {
            if (manaType.maxMana > EPS) {
                type.add(new ManaTypeInfo(element, manaType, manaType.mana / allMaxMana));
            }});
        if (regularMana.maxMana > EPS) type.add(new ManaTypeInfo(Elements.NO_ELEMENT, regularMana, regularMana.mana / allMaxMana));
        return type;
    }

    public static class ManaType {
        double mana;
        final double maxMana;

        ManaType (double mana, double maxMana) {
            this.mana = mana;
            this.maxMana = maxMana;
        }

        public double getMaxMana() {
            return maxMana;
        }
        public double getMana() {
            return mana;
        }
    }

    public record ManaTypeInfo (Element element, ManaType manaType, double percentage) {}
}

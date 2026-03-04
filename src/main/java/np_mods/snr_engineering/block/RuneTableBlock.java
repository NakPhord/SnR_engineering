package np_mods.snr_engineering.block;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import np_mods.snr_engineering.item.SpellCastable;
import np_mods.snr_engineering.network.ModPackets;

public class RuneTableBlock extends Block {

    private static final VoxelShape SHAPE;

    public RuneTableBlock(Settings settings) {
        super(settings);
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (world.isClient) {
            return ActionResult.SUCCESS;
        }
        if (player.getStackInHand(hand).getItem() instanceof SpellCastable) {
            PacketByteBuf buf = PacketByteBufs.create();
            buf.writeItemStack(player.getStackInHand(hand));
            ServerPlayNetworking.send((ServerPlayerEntity) player, ModPackets.OPEN_RUNE_GRID_ID, buf);
        }
        return super.onUse(state, world, pos, player, hand, hit);
    }

    static {
        VoxelShape bottom = Block.createCuboidShape(1, 0, 1, 15, 3, 15);
        VoxelShape middle = Block.createCuboidShape(5, 3, 5, 11, 13, 11);
        VoxelShape top = Block.createCuboidShape(1, 13, 1, 15, 16, 15);
        SHAPE = VoxelShapes.union(bottom, middle, top);
    }
}

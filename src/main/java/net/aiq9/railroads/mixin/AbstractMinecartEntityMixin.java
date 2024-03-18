package net.aiq9.railroads.mixin;

import net.aiq9.railroads.block.ModBlocks;
import net.aiq9.railroads.block.custom.rails.PoweredCopperRailBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractMinecartEntity.class)
public class AbstractMinecartEntityMixin {
    @Redirect(method = "moveOnRail", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/BlockState;isOf(Lnet/minecraft/block/Block;)Z"), require = 1)
    private boolean injectedPoweredRailCheck(BlockState state, Block POWERED_RAIL) {
        return state.isOf(POWERED_RAIL) || state.isOf(ModBlocks.COPPER_POWERED_RAIL);
    }

    @Inject(method = "moveOnRail", at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/entity/vehicle/AbstractMinecartEntity;getVelocity()Lnet/minecraft/util/math/Vec3d;",
            shift = At.Shift.AFTER,
            ordinal = 9
    ), cancellable = true, require = 1)
    private void injectedCopperRailCallback(BlockPos pos, BlockState state, CallbackInfo ci) {
        if (state.isOf(ModBlocks.COPPER_POWERED_RAIL)) {
            ((PoweredCopperRailBlock) state.getBlock()).affectMinecart((AbstractMinecartEntity) (Object) this, state);
        }
    }
}

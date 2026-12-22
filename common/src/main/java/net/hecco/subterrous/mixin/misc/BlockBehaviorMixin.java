package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.platform.Services;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.AzaleaBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public abstract class BlockBehaviorMixin {

    @Inject(method = "getCollisionShape", at = @At("HEAD"), cancellable = true)
    private void subterrous$azaleaCollision(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context, CallbackInfoReturnable<VoxelShape> cir) {
        if (state.getBlock() instanceof AzaleaBlock) {
            if (context instanceof EntityCollisionContext collisionContext && collisionContext.getEntity() != null) {
                if (Services.CONFIG.getBoolConfigValue("azaleaCollisionChanges")) {
                    VoxelShape shape = state.getShape(level, pos, context);
                    cir.setReturnValue(context.isAbove(shape, pos, false) ? shape : Shapes.empty());
                }
            }
        }
    }
}

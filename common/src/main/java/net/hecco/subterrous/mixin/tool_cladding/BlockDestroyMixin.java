package net.hecco.subterrous.mixin.tool_cladding;

import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.component.ToolCladdingEffectComponents;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
public abstract class BlockDestroyMixin {

    @Inject(method = "spawnDestroyParticles", at = @At("HEAD"), cancellable = true)
    private void subterrous$claddingSoundEffects(Level level, Player player, BlockPos pos, BlockState state, CallbackInfo ci) {
        if (player != null) {
            ToolCladding cladding = player.getMainHandItem().get(STComponents.TOOL_CLADDING.get());
            if (cladding != null) {
                DataComponentMap effects = cladding.material().effects();
                if (effects.has(ToolCladdingEffectComponents.INTERACT_SOUND)) {
                    level.playSound(null, pos, effects.get(ToolCladdingEffectComponents.INTERACT_SOUND).value(), SoundSource.BLOCKS, 0.5f, 1.0f);
                }
                if (effects.has(ToolCladdingEffectComponents.REMOVE_INTERACT_SOUND)) {
                    Minecraft.getInstance().particleEngine.destroy(pos, state);
                    ci.cancel();
                }
            }
        }
    }
}

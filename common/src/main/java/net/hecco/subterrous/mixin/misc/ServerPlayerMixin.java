package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.player.EntityMiningData;
import net.hecco.subterrous.definition.entity.player.EntityMiningDataAccessor;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin implements EntityMiningDataAccessor {
    @Unique
    private final EntityMiningData subterrous$entityMiningData = new EntityMiningData();

    @Inject(method = "tick", at = @At("TAIL"))
    private void setSubterrous$entityMiningData(CallbackInfo ci) {
        subterrous$entityMiningData.tick(((ServerPlayer) (Object)this));
    }

    @Override
    public EntityMiningData subterrous$getEntityMiningData() {
        return subterrous$entityMiningData;
    }

    @Inject(method = "onEquippedItemBroken", at = @At("TAIL"))
    private void subterrous$bulwarkForceDisable(Item item, EquipmentSlot slot, CallbackInfo ci) {
        if (item instanceof BulwarkItem) BulwarkItem.removeAttributeModifiers((ServerPlayer)(Object)this);
    }
}

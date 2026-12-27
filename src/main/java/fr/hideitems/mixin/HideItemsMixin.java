package fr.hideitems.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class HideItemsMixin {
    @Inject(method = "addEntity", at = @At("HEAD"), cancellable = true)
    private void skipItems(CallbackInfo ci, @Local(argsOnly = true) Entity entity) {
        if (entity instanceof ItemEntity) {
            ci.cancel();
        }
    }
}

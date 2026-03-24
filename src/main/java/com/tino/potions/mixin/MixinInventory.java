package com.tino.potions.mixin;

import com.tino.potions.PotionHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Patches potions the moment they are written into a player's inventory slot.
 * setItem is the common write path used by add(), placeItemBackInInventory(),
 * and load() — covering pickup, chest transfer, and world load respectively.
 */
@Mixin(Inventory.class)
public class MixinInventory {

    @Inject(method = "setItem", at = @At("HEAD"))
    private void onSetItem(int slot, ItemStack itemStack, CallbackInfo ci) {
        PotionHelper.makeStackable(itemStack);
    }
}

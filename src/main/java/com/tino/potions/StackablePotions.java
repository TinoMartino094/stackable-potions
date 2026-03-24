package com.tino.potions;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.world.entity.player.Inventory;

public class StackablePotions implements ModInitializer {

    @Override
    public void onInitialize() {
        // Patch potions already sitting in a player's inventory when they log in,
        // covering any stacks that existed before the mod was installed.
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            Inventory inventory = handler.player.getInventory();
            for (int i = 0; i < inventory.getContainerSize(); i++) {
                PotionHelper.makeStackable(inventory.getItem(i));
            }
        });
    }
}
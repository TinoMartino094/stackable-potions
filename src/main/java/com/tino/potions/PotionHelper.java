package com.tino.potions;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;

public class PotionHelper {

    private static final int STACK_SIZE = 16;

    /**
     * If the given stack is a potion (has potion_contents) and is not yet stackable,
     * sets max_stack_size=16 on it as an explicit data component.
     */
    public static void makeStackable(ItemStack stack) {
        if (stack.isEmpty()) return;
        if (!stack.has(DataComponents.POTION_CONTENTS)) return;
        if (stack.getMaxStackSize() > 1) return; // already handled
        stack.set(DataComponents.MAX_STACK_SIZE, STACK_SIZE);
    }
}

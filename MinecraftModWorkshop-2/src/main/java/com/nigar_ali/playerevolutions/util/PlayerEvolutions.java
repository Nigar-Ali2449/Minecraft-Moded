package com.nigar_ali.playerevolutions.util;

import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class PlayerEvolutions {
    public static final String MOD_ID = "playerevolutions" ;
    public static final ItemGroup TAB = new ItemGroup("playerevolutionstab") {

        @Override
        public ItemStack createIcon() {

            return new ItemStack(Items.DIAMOND);

        }
    };
}

package com.nigar_ali.playerevolutions.items;

import com.nigar_ali.playerevolutions.util.PlayerEvolutions;
import net.minecraft.item.Item;

public class ItemBase extends Item {
    public ItemBase() {
        super(new Item.Properties().group(PlayerEvolutions.TAB));
    }
}

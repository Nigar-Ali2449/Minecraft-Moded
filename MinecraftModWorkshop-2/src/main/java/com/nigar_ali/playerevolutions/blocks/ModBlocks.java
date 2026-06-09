package com.nigar_ali.playerevolutions.blocks;

import com.nigar_ali.playerevolutions.util.RegistryHandler;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.RegistryObject;

public class ModBlocks {

    public static final RegistryObject<Block> RUBY_BLOCK =
            RegistryHandler.BLOCKS.register("ruby_block",
                    () -> new Block(Block.Properties.create(Material.IRON)));


}
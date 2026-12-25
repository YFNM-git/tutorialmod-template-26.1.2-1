package com.thhp.thhpmod.block;

import com.thhp.thhpmod.TutorialMod;
import com.thhp.thhpmod.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(TutorialMod.MODID);

    public static final DeferredBlock<Block> LIFELILY = registerBlock("lifelily",
            properties -> new Block(properties.strength(0)));
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function){
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        return toReturn;
    }
    private static  <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.registerItem(name, (properties ->  new BlockItem(block.get(), properties.useBlockDescriptionPrefix())));
    }

    public static void register (IEventBus eventBus) {
        BLOCKS.register(eventBus);

    }
}

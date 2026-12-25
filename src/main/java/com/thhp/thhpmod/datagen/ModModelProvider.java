package com.thhp.thhpmod.datagen;

import com.thhp.thhpmod.TutorialMod;
import com.thhp.thhpmod.block.ModBlocks;
import com.thhp.thhpmod.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.FlowerBlock;

import static com.thhp.thhpmod.block.ModBlocks.LIFELILY;

public class ModModelProvider extends ModelProvider {

    public ModModelProvider(PackOutput output) {
        super(output, TutorialMod.MODID);
    }
    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels){
        itemModels.generateFlatItem(ModItems.DURASTEEL.get(), ModelTemplates.FLAT_ITEM);
        blockModels.createCrossBlock (LIFELILY.get(), BlockModelGenerators.PlantType.NOT_TINTED);
    }


}

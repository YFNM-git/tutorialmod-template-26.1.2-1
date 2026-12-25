package com.thhp.thhpmod.creativemodetab;

import com.thhp.thhpmod.TutorialMod;
import com.thhp.thhpmod.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public class ModCreativeModeTabs {
public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MODID);
public static final Supplier<CreativeModeTab> STAR_WARS_TAB = CREATIVE_MODE_TABS.register("star_wars_tab",
        () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.DURASTEEL.get()))
                .title(Component.translatable("creative.tutorialmod.star_wars_tab"))
                .displayItems((itemDisplayParameters, output) -> {
                    output.accept(ModItems.DURASTEEL);
                }).build());

public static void register(IEventBus eventBus){
    CREATIVE_MODE_TABS.register(eventBus);
}
}

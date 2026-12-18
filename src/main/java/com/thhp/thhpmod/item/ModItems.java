package com.thhp.thhpmod.item;

import com.thhp.thhpmod.TutorialMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TutorialMod.MODID);

    public static final DeferredItem<Item> LIFELILY = ITEMS.registerSimpleItem("lifelily");

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

}

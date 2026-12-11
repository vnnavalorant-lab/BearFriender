package com.bearfriender;

import com.bearfriender.registry.ModEntities;
import com.bearfriender.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(BearFrienderMod.MOD_ID)
public class BearFrienderMod {
    public static final String MOD_ID = "bearfriender";

    public BearFrienderMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(modBus);
        ModItems.ITEMS.register(modBus);
    }
}

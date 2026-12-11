package com.bearfriender.registry;

import com.bearfriender.BearFrienderMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, BearFrienderMod.MOD_ID);

    public static final RegistryObject<Item> BEARFRIENDER_SPAWN_EGG = ITEMS.register(
            "bearfriender_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BEARFRIENDER, 0x4B2A6E, 0xD9B38C, new Item.Properties()));
}

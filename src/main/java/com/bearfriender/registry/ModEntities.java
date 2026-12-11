package com.bearfriender.registry;

import com.bearfriender.BearFrienderMod;
import com.bearfriender.entity.BearFrienderEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, BearFrienderMod.MOD_ID);

    // Hitbox: largura x altura em blocos. O modelo tem ~74 pixels de altura (~4.6 blocos).
    public static final RegistryObject<EntityType<BearFrienderEntity>> BEARFRIENDER = ENTITIES.register(
            "bearfriender",
            () -> EntityType.Builder.of(BearFrienderEntity::new, MobCategory.MONSTER)
                    .sized(1.6F, 4.6F)
                    .clientTrackingRange(10)
                    .build("bearfriender"));
}

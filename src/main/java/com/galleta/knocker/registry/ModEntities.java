package com.galleta.knocker.registry;

import com.galleta.knocker.KnockerMod;
import com.galleta.knocker.entity.KnockerEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, KnockerMod.MODID);
    public static final RegistryObject<EntityType<KnockerEntity>> KNOCKER = ENTITY_TYPES.register("knocker",
            () -> EntityType.Builder.of(KnockerEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).clientTrackingRange(10).build("knocker"));
}

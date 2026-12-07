package com.galleta.knocker.registry;

import com.galleta.knocker.KnockerMod;
import com.galleta.knocker.item.WhisperItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, KnockerMod.MODID);
    public static final RegistryObject<Item> WHISPER = ITEMS.register("the_whisper", () -> new WhisperItem(new Item.Properties().stacksTo(1)));
}

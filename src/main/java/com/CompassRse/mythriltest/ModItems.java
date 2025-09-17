package com.CompassRse.mythriltest;

import com.CompassRse.mythriltest.items.MythrilSword;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MythrilTest.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MythrilTest.MODID);

    public static final RegistryObject<Item> MYTHRIL_SWORD = MythrilSword.register();

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
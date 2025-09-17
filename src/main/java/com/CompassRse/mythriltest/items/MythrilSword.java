package com.CompassRse.mythriltest.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.RegistryObject;
import com.CompassRse.mythriltest.ModItems;

public class MythrilSword {

    public static RegistryObject<Item> register(){
        return ModItems.ITEMS.register("mythril_sword",
            () -> new SwordItem(
                Tiers.DIAMOND,  // vanilla material
                3,              // attack damage bonus
                -2.4f,          // attack speed
                new Item.Properties()
        ));
    }
}
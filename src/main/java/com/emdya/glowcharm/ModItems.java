package com.emdya.glowcharm;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    // Define your item
    public static final Item GLOW_CHARM =
        new GlowCharmItem(new Item.Settings().maxCount(1));

    public static void registerItems() {
        //  Correct registration call for modern Fabric
        Registry.register(Registries.ITEM,
                Identifier.of(GlowCharmMod.MOD_ID, "glow_charm"),
                GLOW_CHARM);

        GlowCharmMod.LOGGER.info("Registered GlowCharm item");
    }
}

package com.emdya.glowcharm;

import net.fabricmc.api.ModInitializer; //Called when mod loads in
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GlowCharmMod implements ModInitializer {
    public static final String MOD_ID = "glowcharm"; //Unique identifier for the mod
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("GlowCharm mod loaded successfully!"); //Custom message indicating mod loaded in successfully
    }
}

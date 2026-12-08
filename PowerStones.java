package com.hussein.powerstones;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PowerStones implements ModInitializer {
    public static final String MOD_ID = "powerstones";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Power Stones project loaded. Stone registration and gameplay systems are next.");
    }
}

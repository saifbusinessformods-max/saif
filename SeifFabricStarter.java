package com.seif.starter;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SeifFabricStarter implements ModInitializer {
    public static final String MOD_ID = "seif_fabric_starter";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Seif Fabric Starter initialized for Minecraft 1.21.11!");
    }
}

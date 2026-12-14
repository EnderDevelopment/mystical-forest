package com.example.bastdoor;

import net.fabricmc.api.ModInitializer;

public class BastDoorMod implements ModInitializer {
    public static final String MOD_ID = "bastdoor";

    @Override
    public void onInitialize() {
        ModBlocks.init();
    }
}

package net.boborex6666.duststalker;

import net.fabricmc.api.ModInitializer;

public final class DuststalkerMod implements ModInitializer {
    public static final String MOD_ID = "duststalker";

    @Override
    public void onInitialize() {
        ModEntities.initialize();
        System.out.println("[Duststalker] Registered the Duststalker mob.");
    }
}

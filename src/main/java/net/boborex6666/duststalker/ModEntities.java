package net.boborex6666.duststalker;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    public static final ResourceKey<EntityType<?>> DUSTSTALKER_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(DuststalkerMod.MOD_ID, "duststalker"));

    public static final EntityType<DuststalkerEntity> DUSTSTALKER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            DUSTSTALKER_KEY,
            EntityType.Builder.of(DuststalkerEntity::new, MobCategory.MONSTER)
                    .sized(0.9F, 2.2F)
                    .clientTrackingRange(8)
                    .build(DUSTSTALKER_KEY)
    );

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(DUSTSTALKER, DuststalkerEntity.createAttributes());
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(DuststalkerMod.MOD_ID, "duststalker_deserts"))),
                MobCategory.MONSTER,
                DUSTSTALKER,
                10,
                1,
                1
        );
    }

    private ModEntities() {}
}

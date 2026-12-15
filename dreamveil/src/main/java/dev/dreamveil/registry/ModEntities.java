package dev.dreamveil.registry;

import dev.dreamveil.Dreamveil;
import dev.dreamveil.entity.DreamWarden;
import dev.dreamveil.entity.HollowKnight;
import dev.dreamveil.entity.RuneArcher;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    public static final EntityType<HollowKnight> HOLLOW_KNIGHT = register("hollow_knight",
            EntityType.Builder.of(HollowKnight::new, MobCategory.MONSTER).sized(0.6f, 1.95f).clientTrackingRange(8));
    public static final EntityType<RuneArcher> RUNE_ARCHER = register("rune_archer",
            EntityType.Builder.of(RuneArcher::new, MobCategory.MONSTER).sized(0.6f, 1.99f).clientTrackingRange(8));
    public static final EntityType<DreamWarden> DREAM_WARDEN = register("dream_warden",
            EntityType.Builder.of(DreamWarden::new, MobCategory.MONSTER).sized(0.6f, 1.95f).clientTrackingRange(10));

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Dreamveil.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void init() {
        FabricDefaultAttributeRegistry.register(HOLLOW_KNIGHT, HollowKnight.knightAttributes());
        FabricDefaultAttributeRegistry.register(RUNE_ARCHER, RuneArcher.archerAttributes());
        FabricDefaultAttributeRegistry.register(DREAM_WARDEN, DreamWarden.wardenAttributes());
    }
}

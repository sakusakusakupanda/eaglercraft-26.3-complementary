package dev.dreamveil.registry;

import dev.dreamveil.Dreamveil;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item DREAM_SHARD = reg("dream_shard");

    private static Item reg(String name) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Dreamveil.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(new Item.Properties().setId(key)));
    }

    public static void init() {
        // forces static initialisation
    }
}

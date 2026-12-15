package dev.dreamveil.registry;

import dev.dreamveil.Dreamveil;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModTabs {
    public static void init() {
        ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Dreamveil.id("main"));
        CreativeModeTab tab = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                .title(Component.translatable("itemGroup.dreamveil.main"))
                .icon(() -> new ItemStack(ModBlocks.LUMINOUS_CRYSTAL_BLOCK))
                .displayItems((params, output) -> {
                    ModBlocks.ALL.values().forEach(b -> output.accept(b));
                    output.accept(ModItems.DREAM_SHARD);
                })
                .build();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, tab);
    }
}

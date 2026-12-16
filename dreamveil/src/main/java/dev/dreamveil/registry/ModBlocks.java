package dev.dreamveil.registry;

import dev.dreamveil.Dreamveil;
import dev.dreamveil.block.GlowFlowerBlock;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
    public static final Map<String, Block> ALL = new LinkedHashMap<>();

    public static final Block DREAM_STONE = reg("dream_stone", 0, 2.0f, SoundType.STONE, MapColor.TERRACOTTA_PURPLE, true);
    public static final Block STARLIT_SOIL = reg("starlit_soil", 0, 0.8f, SoundType.GRAVEL, MapColor.COLOR_BLUE, false);
    public static final Block LUMINOUS_CRYSTAL_BLOCK = reg("luminous_crystal_block", 14, 1.5f, SoundType.AMETHYST, MapColor.COLOR_LIGHT_BLUE, true);
    public static final Block CRYSTAL_BRICKS = reg("crystal_bricks", 7, 2.0f, SoundType.STONE, MapColor.COLOR_LIGHT_BLUE, true);
    public static final Block AURORA_STONE = reg("aurora_stone", 6, 2.0f, SoundType.STONE, MapColor.COLOR_CYAN, true);
    public static final Block ASHEN_BLOOM_STONE = reg("ashen_bloom_stone", 9, 2.0f, SoundType.NETHER_BRICKS, MapColor.COLOR_BLACK, true);
    public static final Block EMBER_PRISM = reg("ember_prism", 13, 1.5f, SoundType.AMETHYST, MapColor.COLOR_ORANGE, true);
    public static final Block NEBULA_STONE = reg("nebula_stone", 4, 3.0f, SoundType.STONE, MapColor.COLOR_MAGENTA, true);
    public static final Block VOID_PRISM = reg("void_prism", 11, 1.5f, SoundType.AMETHYST, MapColor.COLOR_PURPLE, true);
    public static final Block DUNGEON_BRICKS = reg("dungeon_bricks", 0, 3.0f, SoundType.DEEPSLATE_BRICKS, MapColor.COLOR_GRAY, true);
    public static final Block RUNE_STONE = reg("rune_stone", 8, 3.0f, SoundType.DEEPSLATE_BRICKS, MapColor.COLOR_CYAN, true);

    // transparent / cut-out blocks: the render layer is chosen automatically from the texture in 26.x
    public static final Block AURORA_GLASS = regSoft("aurora_glass", 8, 0.3f, SoundType.GLASS, MapColor.COLOR_CYAN);
    public static final Block LUMINA_LEAVES = regSoft("lumina_leaves", 7, 0.2f, SoundType.GRASS, MapColor.COLOR_CYAN);
    public static final Block BLOSSOM_LEAVES = regSoft("blossom_leaves", 5, 0.2f, SoundType.GRASS, MapColor.COLOR_PINK);

    public static final Block MOON_BLOOM = regFlower("moon_bloom", 9, MapColor.COLOR_LIGHT_BLUE);
    public static final Block STAR_LILY = regFlower("star_lily", 10, MapColor.COLOR_PINK);
    public static final Block VOID_ORCHID = regFlower("void_orchid", 11, MapColor.COLOR_PURPLE);

    private static ResourceKey<Block> blockKey(String name) {
        return ResourceKey.create(Registries.BLOCK, Dreamveil.id(name));
    }

    private static Block add(String name, ResourceKey<Block> key, Block block) {
        Registry.register(BuiltInRegistries.BLOCK, key, block);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Dreamveil.id(name));
        Registry.register(BuiltInRegistries.ITEM, itemKey,
                new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));
        ALL.put(name, block);
        return block;
    }

    private static Block reg(String name, int light, float hardness, SoundType sound, MapColor color, boolean needsTool) {
        ResourceKey<Block> key = blockKey(name);
        BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
                .mapColor(color)
                .strength(hardness, 6.0f)
                .sound(sound)
                .lightLevel(state -> light)
                .setId(key);
        if (needsTool) {
            props = props.requiresCorrectToolForDrops();
        }
        return add(name, key, new Block(props));
    }

    private static Block regSoft(String name, int light, float hardness, SoundType sound, MapColor color) {
        ResourceKey<Block> key = blockKey(name);
        BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
                .mapColor(color)
                .strength(hardness)
                .sound(sound)
                .lightLevel(state -> light)
                .noOcclusion()
                .isSuffocating((state, level, pos) -> false)
                .isViewBlocking((state, level, pos, box) -> false)
                .setId(key);
        return add(name, key, new Block(props));
    }

    private static Block regFlower(String name, int light, MapColor color) {
        ResourceKey<Block> key = blockKey(name);
        BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
                .mapColor(color)
                .noCollision()
                .instabreak()
                .sound(SoundType.GRASS)
                .lightLevel(state -> light)
                .noOcclusion()
                .setId(key);
        return add(name, key, new GlowFlowerBlock(props));
    }

    public static void init() {
        // forces static initialisation
    }
}

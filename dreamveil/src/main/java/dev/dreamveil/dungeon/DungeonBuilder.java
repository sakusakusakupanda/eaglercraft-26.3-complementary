package dev.dreamveil.dungeon;

import dev.dreamveil.Dreamveil;
import dev.dreamveil.registry.ModBlocks;
import dev.dreamveil.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.loot.LootTable;

/** Builds one 15x15 dungeon fully inside the chunk that starts at origin. */
public final class DungeonBuilder {
    private static final int HALF = 7;
    private static final int HEIGHT = 7; // ceiling is at floorY + HEIGHT
    private static final int FLAGS = 2;  // UPDATE_CLIENTS only

    private enum Kind { OVERWORLD, NETHER, END }

    public static void build(ServerLevel level, BlockPos origin) {
        Kind kind;
        if (level.dimension() == Level.OVERWORLD) {
            kind = Kind.OVERWORLD;
        } else if (level.dimension() == Level.NETHER) {
            kind = Kind.NETHER;
        } else if (level.dimension() == Level.END) {
            kind = Kind.END;
        } else {
            return;
        }
        RandomSource rnd = level.getRandom();
        int cx = origin.getX() + 8;
        int cz = origin.getZ() + 8;

        int floorY;
        switch (kind) {
            case OVERWORLD -> floorY = -40 + rnd.nextInt(30);
            case NETHER -> floorY = 40 + rnd.nextInt(50);
            default -> {
                int top = level.getHeight(Heightmap.Types.WORLD_SURFACE, cx, cz);
                if (top < 20) {
                    return; // void
                }
                floorY = top - 6;
            }
        }
        if (floorY < level.getMinY() + 2) {
            return;
        }

        BlockState wall;
        BlockState accent;
        BlockState pillar = ModBlocks.CRYSTAL_BRICKS.defaultBlockState();
        BlockState rune = ModBlocks.RUNE_STONE.defaultBlockState();
        String loot;
        switch (kind) {
            case NETHER -> {
                wall = ModBlocks.ASHEN_BLOOM_STONE.defaultBlockState();
                accent = ModBlocks.EMBER_PRISM.defaultBlockState();
                loot = "chests/ember_sanctum";
            }
            case END -> {
                wall = ModBlocks.NEBULA_STONE.defaultBlockState();
                accent = ModBlocks.VOID_PRISM.defaultBlockState();
                loot = "chests/void_citadel";
            }
            default -> {
                wall = ModBlocks.DUNGEON_BRICKS.defaultBlockState();
                accent = ModBlocks.LUMINOUS_CRYSTAL_BLOCK.defaultBlockState();
                loot = "chests/crystal_crypt";
            }
        }
        BlockState air = Blocks.AIR.defaultBlockState();
        BlockState dungeonBricks = ModBlocks.DUNGEON_BRICKS.defaultBlockState();

        // shell + interior
        for (int dx = -HALF; dx <= HALF; dx++) {
            for (int dz = -HALF; dz <= HALF; dz++) {
                for (int dy = 0; dy <= HEIGHT; dy++) {
                    boolean edge = Math.abs(dx) == HALF || Math.abs(dz) == HALF || dy == 0 || dy == HEIGHT;
                    BlockState state;
                    if (!edge) {
                        state = air;
                    } else if (dy == 0) {
                        state = ((dx + dz) & 1) == 0 ? rune : dungeonBricks;
                    } else {
                        float f = rnd.nextFloat();
                        state = f < 0.06f ? accent : (f < 0.20f ? rune : wall);
                    }
                    set(level, new BlockPos(cx + dx, floorY + dy, cz + dz), state);
                }
            }
        }

        // pillars
        for (int sx = -1; sx <= 1; sx += 2) {
            for (int sz = -1; sz <= 1; sz += 2) {
                for (int dy = 1; dy <= 5; dy++) {
                    set(level, new BlockPos(cx + sx * 4, floorY + dy, cz + sz * 4), pillar);
                }
                set(level, new BlockPos(cx + sx * 4, floorY + 6, cz + sz * 4), accent);
            }
        }

        // altar + chest
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                set(level, new BlockPos(cx + dx, floorY + 1, cz + dz), rune);
            }
        }
        BlockPos chestPos = new BlockPos(cx, floorY + 2, cz);
        set(level, chestPos, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.NORTH));
        if (level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest) {
            ResourceKey<LootTable> key = ResourceKey.create(Registries.LOOT_TABLE, Dreamveil.id(loot));
            chest.setLootTable(key, rnd.nextLong());
        }

        if (kind == Kind.OVERWORLD) {
            buildShaft(level, cx, cz - 6, floorY, wall, accent);
        } else {
            // doors on all four sides so the vault can be reached from caves / by digging
            for (int d = -1; d <= 1; d++) {
                for (int dy = 1; dy <= 2; dy++) {
                    set(level, new BlockPos(cx + d, floorY + dy, cz - HALF), air);
                    set(level, new BlockPos(cx + d, floorY + dy, cz + HALF), air);
                    set(level, new BlockPos(cx - HALF, floorY + dy, cz + d), air);
                    set(level, new BlockPos(cx + HALF, floorY + dy, cz + d), air);
                }
            }
        }

        // monsters
        int knights = 3 + rnd.nextInt(3);
        int archers = 2 + rnd.nextInt(3);
        for (int i = 0; i < knights; i++) {
            spawn(level, ModEntities.HOLLOW_KNIGHT, randomSpot(rnd, cx, cz, floorY));
        }
        for (int i = 0; i < archers; i++) {
            spawn(level, ModEntities.RUNE_ARCHER, randomSpot(rnd, cx, cz, floorY));
        }
        if (rnd.nextFloat() < 0.35f) {
            spawn(level, ModEntities.DREAM_WARDEN, new BlockPos(cx, floorY + 1, cz + 4));
        }
        Dreamveil.LOGGER.info("Dreamveil dungeon ({}) generated at {} {} {}", kind, cx, floorY, cz);
    }

    private static void buildShaft(ServerLevel level, int sx, int sz, int floorY, BlockState wall, BlockState accent) {
        int top = level.getHeight(Heightmap.Types.WORLD_SURFACE, sx, sz);
        int ceiling = floorY + HEIGHT;
        int wallTop = top + 2;
        if (wallTop <= ceiling + 1) {
            return; // not enough depth for a shaft
        }
        BlockState ladder = Blocks.LADDER.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, Direction.SOUTH);
        BlockState air = Blocks.AIR.defaultBlockState();
        for (int y = ceiling; y <= wallTop; y++) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dz == 0) {
                        continue;
                    }
                    set(level, new BlockPos(sx + dx, y, sz + dz), wall);
                }
            }
        }
        for (int y = floorY + 1; y <= top + 1; y++) {
            set(level, new BlockPos(sx, y, sz), ladder);
        }
        // entrance on the south side
        set(level, new BlockPos(sx, top, sz + 1), air);
        set(level, new BlockPos(sx, top + 1, sz + 1), air);
        // beacon pillars
        for (int cxo = -1; cxo <= 1; cxo += 2) {
            for (int czo = -1; czo <= 1; czo += 2) {
                for (int k = 1; k <= 3; k++) {
                    set(level, new BlockPos(sx + cxo, wallTop + k, sz + czo), k == 3 ? accent : wall);
                }
            }
        }
    }

    private static BlockPos randomSpot(RandomSource rnd, int cx, int cz, int floorY) {
        for (int tries = 0; tries < 10; tries++) {
            int dx = rnd.nextInt(11) - 5;
            int dz = rnd.nextInt(11) - 5;
            if (Math.abs(dx) <= 2 && Math.abs(dz) <= 2) {
                continue; // altar
            }
            if (Math.abs(dx) == 4 && Math.abs(dz) == 4) {
                continue; // pillars
            }
            return new BlockPos(cx + dx, floorY + 1, cz + dz);
        }
        return new BlockPos(cx + 5, floorY + 1, cz + 5);
    }

    private static <T extends Mob> void spawn(ServerLevel level, EntityType<T> type, BlockPos pos) {
        T mob = type.create(level, EntitySpawnReason.STRUCTURE);
        if (mob == null) {
            return;
        }
        mob.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), EntitySpawnReason.STRUCTURE, null);
        mob.setPersistenceRequired();
        level.addFreshEntity(mob);
    }

    private static void set(ServerLevel level, BlockPos pos, BlockState state) {
        level.setBlock(pos, state, FLAGS);
    }

    private DungeonBuilder() {}
}

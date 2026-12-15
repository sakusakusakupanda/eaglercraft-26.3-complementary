package dev.dreamveil.dungeon;

import dev.dreamveil.Dreamveil;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;

/**
 * Schedules dungeon generation for freshly generated chunks.
 * Generation itself happens one tick later (see DungeonBuilder) so that we never touch
 * the world from inside the chunk-load callback.
 */
public final class DungeonManager {
    private record Pending(BlockPos origin, int ttl) {}

    private static final Map<ServerLevel, ArrayDeque<Pending>> QUEUES = new HashMap<>();

    private static int chanceDenominator(ServerLevel level) {
        if (level.dimension() == Level.OVERWORLD) {
            return 60;
        }
        if (level.dimension() == Level.NETHER) {
            return 45;
        }
        if (level.dimension() == Level.END) {
            return 8;
        }
        return 0;
    }

    public static void init() {
        ServerChunkEvents.CHUNK_LOAD.register((level, chunk, newlyGenerated) -> {
            if (!newlyGenerated) {
                return;
            }
            int denom = chanceDenominator(level);
            if (denom <= 0) {
                return;
            }
            ChunkPos cp = chunk.getPos();
            BlockPos origin = new BlockPos(cp.getMinBlockX(), 0, cp.getMinBlockZ());
            if (level.dimension() == Level.END && Math.abs(origin.getX()) < 160 && Math.abs(origin.getZ()) < 160) {
                return; // keep the central dragon island clean
            }
            RandomSource rnd = RandomSource.create(level.getSeed() * 31L + cp.pack() * 0x9E3779B97F4A7C15L + 0xD12EA11L);
            if (rnd.nextInt(denom) != 0) {
                return;
            }
            QUEUES.computeIfAbsent(level, l -> new ArrayDeque<>()).add(new Pending(origin, 400));
        });

        ServerTickEvents.END_LEVEL_TICK.register(level -> {
            ArrayDeque<Pending> queue = QUEUES.get(level);
            if (queue == null || queue.isEmpty()) {
                return;
            }
            Pending p = queue.poll();
            if (!level.hasChunkAt(p.origin())) {
                if (p.ttl() > 0) {
                    queue.add(new Pending(p.origin(), p.ttl() - 1));
                }
                return;
            }
            try {
                DungeonBuilder.build(level, p.origin());
            } catch (Throwable t) {
                Dreamveil.LOGGER.error("Dreamveil dungeon generation failed at " + p.origin(), t);
            }
        });

        ServerLifecycleEvents.SERVER_STOPPED.register(server -> QUEUES.clear());
    }
}

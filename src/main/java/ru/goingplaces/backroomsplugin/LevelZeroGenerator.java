package ru.goingplaces.backroomsplugin;

import grids.algorithms.roomgen.RoomsStep;

import grids.algorithms.snakes.SnakeEater;
import grids.blockbased.BlockGrid;
import ru.goingplaces.backroomsplugin.converters.BlockGridConverter;
import ru.goingplaces.backroomsplugin.materialgetters.SingleMaterialGetter;
import org.bukkit.Material;
import org.bukkit.generator.WorldInfo;
import org.jetbrains.annotations.NotNull;
import ru.goingplaces.backroomsplugin.utilities.ChunkUtils;
import ru.goingplaces.backroomsplugin.utilities.Span2i;

import java.util.Random;


public class LevelZeroGenerator extends BackroomsLevelGenerator {

    private final Material floor = Material.GREEN_WOOL;
    private final Material roof = Material.SMOOTH_STONE;
    private final Material lamp = Material.REDSTONE_LAMP;
    private final Material wallMaterial = Material.SANDSTONE;

    private int axis = 100;

    private void fillFloor(ChunkData chunkData) {
        ChunkUtils.fillLayer(chunkData, axis, new SingleMaterialGetter(floor));
    }

    private void fillRoof(ChunkData chunkData, Random random, int chunkX, int chunkZ, int height) {
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int gap = 4;
                boolean first = (x + chunkX * 16) % gap == 0;
                boolean second = (z + chunkZ * 16) % gap == 0;
                chunkData.setBlock(x, axis + height + 2, z, Material.BARRIER);
                if (first && second) {
                    chunkData.setBlock(x,  axis + height, z, lamp);
                    continue;
                }
                chunkData.setBlock(x, axis + height, z, roof);
            }
        }
    }

    private void fillWalls(ChunkData chunkData, Span2i vSpan, Random random, int kmFromSpawn){
        BlockGrid grid = new BlockGrid(16, 16);
        if (random.nextBoolean()) {
            new SnakeEater(
                    kmFromSpawn + 4,
                    (random.nextInt(10) + 5) * 7,
                    grid)
                    .run();
        } else {
            var alg = new RoomsStep(random, grid);
            for (int i = 0; i < 70; i++) {
                alg.iterate();
            }
        }
        new BlockGridConverter(vSpan).convert(chunkData, grid, new SingleMaterialGetter(wallMaterial));
    }

    @Override
    public void generateSurface(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ, @NotNull ChunkData chunkData) {
        int kmFromSpawn = ChunkUtils.blocksFromZero(chunkX, chunkZ) / 1000;
        int height = 5 + kmFromSpawn;
        Span2i vSpan = new Span2i(axis + 1, axis + height - 1);
        fillFloor(chunkData);
        fillRoof(chunkData, random, chunkX, chunkZ, height);
        fillWalls(chunkData, vSpan, random, kmFromSpawn);
    }
}


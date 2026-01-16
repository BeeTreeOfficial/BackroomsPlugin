package ru.goingplaces.backroomsplugin;

import org.bukkit.Material;
import org.bukkit.generator.WorldInfo;
import org.jetbrains.annotations.NotNull;
import ru.goingplaces.backroomsplugin.materialgetters.SingleMaterialGetter;
import ru.goingplaces.backroomsplugin.utilities.ChunkUtils;
import ru.goingplaces.backroomsplugin.utilities.Span2i;

import java.util.Random;

public class LevelOneGenerator extends BackroomsLevelGenerator {
    private final Material floor = Material.STONE;
    private final Material roof = Material.POLISHED_BASALT;
    private final Material lamp = Material.GLOWSTONE;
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

    @Override
    public void generateSurface(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ, @NotNull ChunkData chunkData) {
        int kmFromSpawn = ChunkUtils.blocksFromZero(chunkX, chunkZ) / 1000;
        int height = 5 + kmFromSpawn;
        fillFloor(chunkData);
        fillRoof(chunkData, random, chunkX, chunkZ, height);
    }


}

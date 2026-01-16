package ru.goingplaces.backroomsplugin.utilities;

import org.bukkit.generator.ChunkGenerator;
import ru.goingplaces.backroomsplugin.modulesystem.MaterialGetter;

public class ChunkUtils {
   public static void fillLayer(ChunkGenerator.ChunkData chunkData, int axis, MaterialGetter materialGetter) {
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                chunkData.setBlock(x, axis, z, materialGetter.getMaterial());
            }
        }
   }

   public static int blocksFromZero(int chunkX, int chunkZ){
       int x = chunkX * 16;
       int z = chunkZ * 16;
       return (int) Math.sqrt(x * x + z * z);
   }

}

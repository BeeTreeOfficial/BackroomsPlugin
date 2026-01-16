package ru.goingplaces.backroomsplugin.modulesystem.pillars;

import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.generator.ChunkGenerator;
import org.joml.Vector2i;
import ru.goingplaces.backroomsplugin.modulesystem.walls.Insertable;

import java.util.Random;

public class PitsGenerator implements Insertable {
    @Getter
    private Random random;
    @Getter
    private int start;
    public PitsGenerator(Random random, int start){
        this.random = random;
        this.start = start;
    }

    @Override
    public void insert(ChunkGenerator.ChunkData chunkData) {
        Random random = new Random();
        int n = random.nextInt(30);
        for (int i = 0; i < n; i++) {
            var position = new Vector2i(random.nextInt(15),random.nextInt(15));
            var span = new Vector2i(random.nextInt(7),random.nextInt(7));
            var depth = 100;
            for (int spanX = 0; spanX < span.x; spanX++) {
                for (int spanZ = 0; spanZ < span.y; spanZ++) {
                    for (int d = 0; d < depth; d++) {
                         var pos = new Vector2i(position)
                                .add(new Vector2i(spanX, spanZ));
                         chunkData.setBlock(pos.x, start - d, pos.y, Material.AIR);
                    }

                }
            }
        }
    }
}

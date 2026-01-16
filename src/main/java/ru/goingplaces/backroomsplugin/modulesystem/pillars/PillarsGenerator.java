package ru.goingplaces.backroomsplugin.modulesystem.pillars;

import org.bukkit.generator.ChunkGenerator;
import org.joml.Vector2i;
import org.joml.Vector3i;
import ru.goingplaces.backroomsplugin.modulesystem.MaterialGetter;
import ru.goingplaces.backroomsplugin.modulesystem.walls.Insertable;
import ru.goingplaces.backroomsplugin.modulesystem.walls.SimpleWall;
import ru.goingplaces.backroomsplugin.utilities.Span2i;

import java.util.Random;

public record PillarsGenerator(Random random, Span2i vSpan, Span2i hSpan, MaterialGetter getter) implements Insertable {
    @Override
    public void insert(ChunkGenerator.ChunkData chunkData) {
        int n = random.nextInt(30);
        for (int i = 0; i < n; i++) {
            var builder = SimpleWall.builder();
            builder.vSpan(vSpan);
            builder.position(new Vector2i(random.nextInt(hSpan.from()), random.nextInt(15)));
            builder.materialGetter(getter);
            builder.hSpan(new Span2i(random.nextInt(6), random.nextInt(6)));
            builder.build().insert(chunkData);
        }
    }
}




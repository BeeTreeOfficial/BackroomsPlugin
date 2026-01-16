package ru.goingplaces.backroomsplugin.modulesystem.walls;

import org.bukkit.generator.ChunkGenerator;
import org.joml.Vector2i;
import org.joml.Vector3i;

public interface Insertable {
    void insert(ChunkGenerator.ChunkData chunkData);
}

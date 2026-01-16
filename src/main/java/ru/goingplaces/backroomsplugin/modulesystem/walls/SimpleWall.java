package ru.goingplaces.backroomsplugin.modulesystem.walls;

import lombok.Builder;
import org.bukkit.generator.ChunkGenerator;
import org.joml.Vector2i;
import org.joml.Vector3i;
import ru.goingplaces.backroomsplugin.modulesystem.MaterialGetter;
import ru.goingplaces.backroomsplugin.utilities.Primitives;
import ru.goingplaces.backroomsplugin.utilities.Span2i;

@Builder
public class SimpleWall implements Insertable {
    private MaterialGetter materialGetter;
    private Span2i vSpan;
    private Vector2i position;
    private Span2i hSpan;

    public void setPosition(int x, int z){
        position.x = x;
        position.y = z;
    }

    public void insert(ChunkGenerator.ChunkData chunkData) {
        int isXPositive = Primitives.isPositive(hSpan.first());
        int isZPositive = Primitives.isPositive(hSpan.second());
        for (int x = 0; x != hSpan.first(); x += isXPositive) {
            for (int z = 0; z != hSpan.second(); z += isZPositive){
                for (int height = vSpan.from(); height <= vSpan.to(); height++) {
                    chunkData.setBlock(position.x + x, height, position.y + z, materialGetter.getMaterial());
                }
            }
        }
    }
}

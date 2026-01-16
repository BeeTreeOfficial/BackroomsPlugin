package ru.goingplaces.backroomsplugin.converters;


import org.bukkit.generator.ChunkGenerator;
import grids.blockbased.BlockGrid;
import ru.goingplaces.backroomsplugin.modulesystem.MaterialGetter;
import ru.goingplaces.backroomsplugin.utilities.Span2i;

public record BlockGridConverter(Span2i Vspan) implements IGridConverter<BlockGridConverter> {
    public void convert(ChunkGenerator.ChunkData chunkData, BlockGrid grid, MaterialGetter materialGetter){
        for (int x = 0; x < grid.getWidth(); x++) {
            for (int z = 0; z < grid.getHeight(); z++) {
                if (grid.get(x, z) == null) {
                    continue;
                }
                for (int y = Vspan.from(); y <= Vspan.to(); y++) {
                    chunkData.setBlock(x, y, z, materialGetter.getMaterial());
                }
            }
        }
    }
}

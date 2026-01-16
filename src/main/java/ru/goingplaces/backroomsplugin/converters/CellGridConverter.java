package ru.goingplaces.backroomsplugin.converters;

import grids.enums.Direction;
import grids.wallbased.WallsGrid;
import ru.goingplaces.backroomsplugin.modulesystem.walls.SimpleWall;
import org.bukkit.generator.ChunkGenerator;
import org.joml.Vector3i;

import java.util.Map;
import java.util.Random;

public class CellGridConverter implements IGridConverter<grids.wallbased.WallsGrid> {
    private ChunkGenerator.ChunkData chunkData;
    private grids.wallbased.WallsGrid WallsGrid;
    public CellGridConverter(grids.wallbased.WallsGrid wallsGrid, ChunkGenerator.ChunkData chunkData) {
        this.chunkData = chunkData;
        this.WallsGrid = wallsGrid;
    }
    public ChunkGenerator.ChunkData convert(int startingY, SimpleWall wall, Random random){
        int cellSize = 16 / WallsGrid.getHeight();
        for (int x = 0; x < WallsGrid.getWidth(); x++){
            for (int z = 0; z < WallsGrid.getHeight(); z++){
                convertCell(new Vector3i(x * cellSize, startingY, z * cellSize), wall, cellSize);
            }
        }
        return chunkData;
    }

    private void convertCell(Vector3i position, SimpleWall wall, int cellSize){
        WallsGrid.Cell cell = WallsGrid.get(position.x / cellSize, position.z / cellSize);
        var entrySet =  cell.getWalls().entrySet();
        for (Object object : entrySet){
            Map.Entry<Direction, WallsGrid> gridWalls = (Map.Entry<Direction, WallsGrid>) object;
            var modifyPosition = new Vector3i(position);
        }
    }
}

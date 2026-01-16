package grids.algorithms.roomgen;

import grids.blockbased.BlockGrid;
import grids.blockbased.modules.GridErase;
import grids.utils.shapes.Rectangle2i;
import lombok.Getter;
import org.joml.Vector2i;

public class Room{
    @Getter
    private final Rectangle2i rectangle2i;
    @Getter
    private final BlockGrid grid;


    public Room(Vector2i position, Vector2i dimensions, BlockGrid grid){
        this.grid = grid;
        rectangle2i = new Rectangle2i(position, dimensions);
        new GridErase(position, dimensions).run(grid);
    }
}

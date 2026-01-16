package grids.blockbased.modules;

import grids.blockbased.BlockGrid;
import org.joml.Vector2i;

public record GridErase(Vector2i position, Vector2i dimensions){
    public void run(BlockGrid grid){
        for (int x = 0; x <= dimensions.x; x++) {
            for (int y = 0; y <= dimensions.y; y++) {
                grid.TryRemoveCell(position.x + x, position.y + y);
            }
        }
    }
}

package grids.blockbased;

import grids.AbstractGrid;

public class BlockGrid extends AbstractGrid<BlockCell> {

    public BlockGrid(int width, int height){
        super(width, height, new BlockCell[width][ height]);
        for (int x = 0; x < getWidth(); x ++){
            for (int y = 0; y < getHeight(); y++){
                setCell(new BlockCell(), x,y);
            }
        }
    }


}

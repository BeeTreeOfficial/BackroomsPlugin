package grids.algorithms.snakes;

import lombok.Getter;
import org.joml.Vector2i;
import grids.blockbased.BlockGrid;
import grids.enums.Direction;

import java.util.Random;

public class Snake {
    @Getter
    private Vector2i position;
    @Getter
    private Direction direction;
    @Getter
    private int width;

    private int lifetime;

    public Snake(Vector2i position, Direction direction, int width, int lifetime){
        this.position = position;
        this.direction = direction;
        this.width = width;
        this.lifetime = lifetime;
    }

    public boolean isOver(){
        return lifetime <= 0;
    }


    private void tryRemoveCell(BlockGrid grid, Vector2i position){
        if (!grid.isInBounds(position)) return;
        grid.removeCell(position);
    }

    private void removeArea(BlockGrid grid){
        tryRemoveCell(grid, position);
        int removedInt = (width - 1) / 2;
        for (int i = 0; i < removedInt; i++) {
            switch (direction){
                case EAST, WEST -> {
                    tryRemoveCell(grid, new Vector2i(position).add(0, i));
                    tryRemoveCell(grid, new Vector2i(position).add(0, -1*i));
                } case NORTH, SOUTH -> {
                    tryRemoveCell(grid, new Vector2i(position).add(i, 0));
                    tryRemoveCell(grid, new Vector2i(position).add(-1*i, 0));
                }
            }
        }
    }

    void iterate(BlockGrid grid, Random random) throws SnakeDeath {
        if (lifetime <= 0) throw new SnakeDeath(this);
        if (!grid.isInBounds(position)){
            direction = direction.getOpposite();
        }
        lifetime -= 1;
        removeArea(grid);
        Vector2i nextMovePos = new Vector2i(position)
                .add(direction.getVector2i());
        if (grid.isInBounds(nextMovePos)){
            position = nextMovePos;
            return;
        }
        lifetime -= 10;
        direction = Direction.getRandomDirection(random, direction);
    }

    public void explode(BlockGrid grid, int radius){
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y < radius; y++) {
                if (Math.abs(x) <= radius || Math.abs(y) <= radius){
                    tryRemoveCell(grid, new Vector2i(position).add(x, y));
                }
            }
        }
    }

    public void explode(BlockGrid grid) {
        explode(grid, width);
    }
}

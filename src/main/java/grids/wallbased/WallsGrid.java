package grids.wallbased;

import grids.AbstractGrid;
import grids.ICell;
import org.joml.Vector2i;
import grids.enums.Direction;

import java.util.*;

public class WallsGrid extends AbstractGrid<WallsGrid.Cell> {

    public void setWall(int x, int y, Direction direction, CellWall wall) {
        get(x, y).setWall(direction, wall);
        var vector = direction.getVector2i();
        int newX = (vector.x() + x);
        int newY = (vector.y() + y);
        if (isInBounds(newX, newY)) {
            get(newX, newY).setWall(direction.getOpposite(), wall);
        }
    }

    public void removeWall(int x, int y, Direction direction) {
        get(x, y).removeWall(direction);
        var vector = direction.getVector2i();
        int newX = (vector.x() + x);
        int newY = (vector.y() + y);
        if (isInBounds(newX, newY)) {
            get(newX, newY).removeWall(direction.getOpposite());
        }
    }

    public void removeWallBetween(Vector2i first, Vector2i second) {
        var distanceBetween = new Vector2i(second).sub(first).length();
        var isFirstInBounds = isInBounds(first);
        var isSecondInBounds = isInBounds(second);
        if (distanceBetween != 1 || !isFirstInBounds || !isSecondInBounds)
            throw new IndexOutOfBoundsException("They arent close!");
        var a = Direction.from(new Vector2i(second).sub(first));
        var b = Direction.from(new Vector2i(first).sub(second));
        var firstCell = get(first);
        var secondCell = get(second);
        firstCell.removeWall(a);
        secondCell.removeWall(b);
    }


    public static class Cell implements ICell {
        public String identifier;
        private final HashMap<Direction, CellWall> walls = HashMap.newHashMap(4);

        public Map getWalls() {
            return Collections.unmodifiableMap(walls);
        }

        public CellWall getWall(Direction direction) {
            return walls.get(direction);
        }

        private void setWall(Direction direction, CellWall wall) {
            walls.put(direction, wall);
        }

        public void removeWall(Direction direction) {
            walls.remove(direction);
        }
    }

    public WallsGrid(int width, int height) {
        super(width, height, new Cell[width][height]);
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                setCell(new Cell(), x, y);
            }
        }
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                for (Direction direction : Direction.values()) {
                    setWall(x, y, direction, new CellWall());
                }
            }
        }
    }
}


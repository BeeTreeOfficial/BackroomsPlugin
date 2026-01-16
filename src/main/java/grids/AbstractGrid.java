package grids;

import lombok.AccessLevel;
import lombok.Getter;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class AbstractGrid<CellType extends ICell> {
    @Getter
    private final int width;
    @Getter
    private final int height;
    @Getter(AccessLevel.PROTECTED)
    private CellType[][] grid;

    public AbstractGrid(int width, int height, CellType[][] grid) {
        this.width = width;
        this.height = height;
        this.grid = grid;
    }

    public boolean isInBounds(int x, int y) {
        boolean arentLess = (x >= 0 && y >= 0);
        boolean arentMore = (x < width && y < height);
        return arentLess && arentMore;
    }

    public List<Vector2i> filledList() {
        ArrayList<Vector2i> emptyList = new ArrayList<>(width * height);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (get(x, y) != null){
                    emptyList.add(new Vector2i(x, y));
                }
            }
        }
        return emptyList;
    }

    public boolean isInBounds(Vector2i vector2i) {
        return isInBounds(vector2i.x, vector2i.y);
    }

    public Vector2i getSize() {
        return new Vector2i(getWidth(), getHeight());
    }

    public AbstractGrid<CellType> slice(int x, int z, int width, int height) {
        var something = Arrays.copyOfRange(grid, x, x + width);
        for (int i = 0; i < something.length; i++) {
            something[i] = Arrays.copyOfRange(something[i], z, z + width);
        }
        return new AbstractGrid<>(width, height, something);
    }

    public CellType get(int x, int y) {
        return get(new Vector2i(x, y));
    }

    public CellType get(Vector2i vector2i) {
        return grid[vector2i.x][vector2i.y];
    }

    public boolean TryRemoveCell(int x, int y) {
        return TryRemoveCell(new Vector2i(x, y));
    }

    public boolean TryRemoveCell(Vector2i position) {
        if (!isInBounds(position)) return false;
        removeCell(position);
        return true;
    }

    public ArrayList<CellType> getNeighbors(int x, int y) {
        ArrayList<CellType> list = new ArrayList<>(4);
        int[] offset = new int[]{-1, 1};
        for (int offsetX : offset) {
            if (isInBounds(x + offsetX, y)) {
                list.add(get(x + offsetX, y));
            }
        }
        for (int offsetY : offset) {
            if (isInBounds(x, y + offsetY)) {
                list.add(get(x, y + offsetY));
            }
        }
        return list;
    }

    public ArrayList<Vector2i> getNeighborsPositions(int x, int y) {
        ArrayList<Vector2i> list = new ArrayList<>(4);
        int[] offset = new int[]{-1, 1};
        for (int offsetX : offset) {
            if (isInBounds(x + offsetX, y)) {
                list.add(new Vector2i(x + offsetX, y));
            }
        }
        for (int offsetY : offset) {
            if (isInBounds(x, y + offsetY)) {
                list.add(new Vector2i(x, y + offsetY));
            }
        }
        return list;
    }

    public void setCell(CellType cell, int x, int y) {
        grid[x][y] = cell;
    }

    public void removeCell(Vector2i vector2i) {
        grid[vector2i.x][vector2i.y] = null;
    }

    public ArrayList<CellType> getCells() {
        ArrayList<CellType> cells = new ArrayList<>(width * height);
        for (CellType[] column : grid) {
            Collections.addAll(cells, column);
        }
        return cells;
    }
}

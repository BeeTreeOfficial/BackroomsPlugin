package grids.utils;

import org.joml.Vector2i;

public class VectorUtils {
    public static Vector2i smallestFrom(Vector2i first, Vector2i second){
        int minX = Math.min(first.x, second.x);
        int minY = Math.min(first.y, second.y);
        return new Vector2i(minX, minY);
    }

    public static Vector2i biggestFrom(Vector2i first, Vector2i second){
        int maxX = Math.max(first.x, second.x);
        int maxY = Math.max(first.y, second.y);
        return new Vector2i(maxX, maxY);
    }
}

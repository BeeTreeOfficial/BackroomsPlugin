package grids.utils;

import org.joml.Vector2i;

public class Converter {
    public static String toString(Vector2i vector2i){
        return String.format("{ %s, %s }", vector2i.x, vector2i.y);
    }
}

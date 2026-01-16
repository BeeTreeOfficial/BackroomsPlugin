package grids.utils;

import org.joml.Vector2i;

import java.util.List;
import java.util.Random;

import static java.lang.Math.abs;
import static java.lang.Math.log;

public class Rng {
    public static Vector2i randomPositiveVector2i(Random random, int minValueX, int minValueY, int maxValueX, int maxValueY){
        int boundX = maxValueX - minValueX;
        int boundY = maxValueY - minValueY;
        int x = boundX == 0 ? 1 : random.nextInt(boundX) + minValueX;
        int y = boundY == 0 ? 1 : random.nextInt(boundY) + minValueY;
        return new Vector2i(x, y);
    }
    public static Vector2i randomPositiveVector2i(Random random, int maxValueX, int maxValueY){
        return new Vector2i(
                random.nextInt(maxValueX),
                random.nextInt(maxValueY)
        );
    }

}

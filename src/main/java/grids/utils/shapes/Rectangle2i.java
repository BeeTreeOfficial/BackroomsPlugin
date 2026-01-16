package grids.utils.shapes;

import org.joml.Vector2i;

public class Rectangle2i {
    public Vector2i position;
    public Vector2i dimensions;

    public Rectangle2i(Vector2i position, Vector2i dimensions){
        this.position = position;
        this.dimensions = dimensions;
    }

    public boolean isOverlapping(Rectangle2i other){
        int right = position.x + dimensions.x;
        int theirRight = other.position.x + other.dimensions.x;
        int left = position.x;
        int theirLeft = other.position.x;
        int top = position.y + dimensions.y;
        int bottom = position.y;
        int theirTop = other.position.y + other.dimensions.y;
        int theirBottom = other.position.y;

        boolean isLeft = right < theirLeft;
        boolean isTop = bottom > theirTop;
        boolean isRight = left > theirRight;
        boolean isBottom = top < theirBottom;

        return !(isLeft || isRight || isBottom || isTop);
    }

}

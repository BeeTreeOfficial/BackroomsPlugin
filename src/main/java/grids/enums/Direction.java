package grids.enums;

import org.joml.Vector2i;

import java.util.*;

public enum Direction {
    NORTH,
    EAST,
    SOUTH,
    WEST;

    public static Direction from(Vector2i second) {
        for (var value : values()) {
            var vector = value.getVector2i();
            if (vector.equals(second)) return value;
        }
        throw new IndexOutOfBoundsException("Bruh");
    }

    public Direction getOpposite() {
        return switch (this){
            case NORTH -> Direction.SOUTH;
            case EAST -> Direction.WEST;
            case SOUTH -> Direction.NORTH;
            case WEST -> Direction.EAST;
        };
    }

    public Direction right() {
        return switch (this){
            case NORTH -> Direction.EAST;
            case EAST -> Direction.SOUTH;
            case SOUTH -> Direction.WEST;
            case WEST -> Direction.NORTH;
        };
    }

    public Direction left() {
        return switch (this){
            case NORTH -> Direction.WEST;
            case EAST -> Direction.NORTH;
            case SOUTH -> Direction.EAST;
            case WEST -> Direction.SOUTH;
        };
    }

    public Vector2i getVector2i() {
        return switch (this) {
            case EAST -> new Vector2i(1, 0);
            case WEST -> new Vector2i(-1, 0);
            case NORTH -> new Vector2i(0, 1);
            case SOUTH -> new Vector2i(0, -1);
        };
    }

    public static Direction getRandomDirection(Random random){
        return Direction.values()[random.nextInt(Direction.values().length)];
    }
    public static Direction getRandomDirection(Random random, Direction direction){
        ArrayList<Direction> directions = new ArrayList<>(List.of(Direction.values()));
        directions.remove(direction);
        return directions.get(random.nextInt(2));
    }
}

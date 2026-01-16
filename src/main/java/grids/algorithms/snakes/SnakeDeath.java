package grids.algorithms.snakes;

import lombok.Getter;

public class SnakeDeath extends Throwable {
    @Getter
    private final Snake snake;
    public SnakeDeath(Snake snake){
        this.snake = snake;
    }
}

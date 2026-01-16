package grids.algorithms.snakes;

import lombok.Getter;
import org.joml.Vector2i;
import grids.blockbased.BlockGrid;
import grids.enums.Direction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SnakeEater{
    @Getter
    private boolean isOver = false;
    @Getter
    private Random random = new Random();
    public List<Snake> getSnakes(){
            return Collections.unmodifiableList(snakes);
    }

    private ArrayList<Snake> snakes = new ArrayList<>();
    @Getter
    private BlockGrid grid;

    private int maxWidth;

    public SnakeEater(int maxWidth, int maxSplits, BlockGrid grid){
        this.maxWidth = maxWidth;
        this.splitBalance = maxSplits;
        this.grid = grid;
    }

    private int getRandomWidth(){
        if (maxWidth == 1) return 1;
        else if (maxWidth == 2) return random.nextInt(1) + 1;
        else if (maxWidth == 3) return random.nextInt(2) + 1;
        else if (maxWidth == 4) return random.nextInt(2) + 2;
        return (int)(random.nextInt((int)(maxWidth * 0.2)) + maxWidth * 0.8);
    }

    public void init(){
        Vector2i startingPosition = new Vector2i(0, 0);
        Direction startingDirection = Direction.getRandomDirection(random);
        int startingWidth = random.nextInt(maxWidth) + 1;
        Snake firstSnake = new Snake(startingPosition,  startingDirection, startingWidth, random.nextInt(20) + 30);
        snakes.clear();
        snakes.add(firstSnake);
    }

    public void run() {
        init();
        while (!snakes.isEmpty() && splitBalance > 0) {
            iterate();
        }
    }

    private void splitFrom(Snake snake){
        int snakesAmount = random.nextInt(2) + 1;
        splitBalance -= 1;
        for (int i = 0; i < snakesAmount; i++) {
            snakes.add(
                    new Snake(
                            new Vector2i(snake.getPosition()),
                            Direction.getRandomDirection(random),
                            getRandomWidth(),
                            random.nextInt(10) + 20));
        }
    }
    private int splitBalance;

    private int iterateIndividual(int snakeId){
        Snake snake = snakes.get(snakeId);
        try {
            snake.iterate(grid, random);
        } catch (SnakeDeath e) {
            if (random.nextInt(3) == 1) {
                snake.explode(grid);
            } else{
                splitFrom(snake);
            }
            snakes.remove(snakeId);
            return snakeId - 1;
        }
        return snakeId;
    }

    public void iterate() {
        for (int snakeId = 0; snakeId < snakes.size(); snakeId++) {
            snakeId = iterateIndividual(snakeId);
        }
    }
}

package grids.algorithms.roomgen;

import grids.algorithms.AlgorithmStep;
import grids.blockbased.BlockGrid;
import grids.blockbased.modules.GridErase;
import grids.enums.Direction;
import lombok.Getter;
import org.joml.Vector2i;

import java.util.Random;

public class CreateHallStep implements AlgorithmStep {
    @Getter
    private boolean isFinished = false;

    private BlockGrid grid;
    private Random random;

    public CreateHallStep(Random random, BlockGrid grid){
        this.grid = grid;
        this.random = random;
    }

    @Override
    public void iterate() {
        isFinished = true;
        Direction hallDirection = random.nextBoolean() ? Direction.NORTH : Direction.EAST;
        int width = 1 + random.nextInt(2);
        Vector2i startingPoint = new Vector2i(0, 0);
        Vector2i endPoint = hallDirection.getVector2i().mul(16);
        switch (hallDirection){
            case NORTH -> endPoint.x += width;
            case EAST -> endPoint.y += width;
        }
        new GridErase(startingPoint, endPoint).run(grid);
    }
}

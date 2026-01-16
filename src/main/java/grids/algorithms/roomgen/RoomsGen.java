package grids.algorithms.roomgen;

import grids.algorithms.StepListBasedAlgorithm;
import grids.algorithms.AlgorithmStep;
import grids.blockbased.BlockGrid;

import java.util.Random;

public class RoomsGen extends StepListBasedAlgorithm{
    private final Random random;
    private final BlockGrid grid;

    public RoomsGen(Random random, BlockGrid grid){
        super(
                new AlgorithmStep[]{
                    new CreateHallStep(random, grid),
                    new RoomsStep(random, grid)
                }
        );
        this.random = random;
        this.grid = grid;
    }
}


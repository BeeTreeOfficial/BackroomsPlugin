package grids.algorithms.depthfirst;

import grids.algorithms.StepListBasedAlgorithm;
import grids.algorithms.AlgorithmStep;
import grids.wallbased.WallsGrid;

import java.util.Random;

public class DepthFirstAlgorithm extends StepListBasedAlgorithm {
    public DepthFirstAlgorithm(Random random, WallsGrid cellGrid) {
        super(new AlgorithmStep[]{new DepthFirstStep(random, cellGrid)});
    }
}



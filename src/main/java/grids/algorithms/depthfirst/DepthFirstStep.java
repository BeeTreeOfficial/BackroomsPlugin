package grids.algorithms.depthfirst;

import grids.algorithms.AlgorithmStep;
import grids.utils.Rng;
import grids.wallbased.WallsGrid;
import org.joml.Vector2i;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;

import static java.lang.Math.abs;

public class DepthFirstStep implements AlgorithmStep {
    private WallsGrid grid;
    private Random random;

    public DepthFirstStep(Random random, WallsGrid grid){
        this.grid = grid;
        this.random = random;
        deque.add(Rng.randomPositiveVector2i(this.random, 15, 15));
    }

    @Override
    public boolean isFinished(){
        return (visited.size() >= grid.getHeight() * grid.getWidth());
    }
    private HashSet<Vector2i> visited = HashSet.newHashSet(64);
    private ArrayDeque<Vector2i> deque = new ArrayDeque<>(64);


    public void iterate(){
        if (visited.size() >= grid.getHeight() * grid.getWidth()) return;
        var element = deque.peekFirst();
        visited.add(element);
        var neighbors = grid.getNeighborsPositions(element.x(), element.y());
        Collections.shuffle(neighbors);

        for (var neighborPosition : neighbors){
            if (!visited.contains(neighborPosition)){
                grid.removeWallBetween(element, neighborPosition);
                deque.addFirst(neighborPosition);
                return;
            }
        }
        deque.removeFirst();
    }

}

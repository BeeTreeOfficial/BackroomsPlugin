package grids.algorithms.roomgen;

import grids.algorithms.AlgorithmStep;
import grids.blockbased.BlockGrid;
import grids.utils.VectorUtils;
import grids.utils.shapes.Rectangle2i;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RoomsStep implements AlgorithmStep {

    private Random random;
    private BlockGrid grid;

    private final ArrayList<Room> rooms;

    public RoomsStep(Random random, BlockGrid grid) {
        this.random = random;
        this.grid = grid;
        this.rooms = new ArrayList<>(maxRoomsNum);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    private int maxRoomsNum = 4;

    private Room isOverlappingWith(Rectangle2i rect, List<Room> rooms){
        for (var room: rooms){
            if (rect.isOverlapping(room.getRectangle2i())){
                return room;
            }
        }
        return null;
    }

    private void tryAddRoom(){
        var emptyGrid = grid.filledList();
        if (emptyGrid.size() < 10) return;
        var position = emptyGrid.get(random.nextInt(emptyGrid.size() - 1));
        emptyGrid.remove(position);
        var secondPosition = emptyGrid.get(random.nextInt(emptyGrid.size() - 1));
        Vector2i dimension;
        Vector2i smallest = VectorUtils.smallestFrom(position, secondPosition);
        Vector2i biggest = VectorUtils.biggestFrom(position, secondPosition);
        Vector2i newDimension = new Vector2i(biggest).sub(smallest);
        position = smallest;
        var rect = new Rectangle2i(position, newDimension);
        if (isOverlappingWith(rect, rooms) != null){
            return;
        }
        System.out.format("First: { %s, %s }\n", position.x, position.y);
        System.out.format("Second: { %s, %s }\n", secondPosition.x, secondPosition.y);

        System.out.format("Smallest: { %s, %s }\n", smallest.x, smallest.y);
        System.out.format("Biggest: { %s, %s }\n", biggest.x, biggest.y);

        System.out.format("Dimension: { %s, %s }\n", newDimension.x, newDimension.y);

        dimension = newDimension;
        position = smallest;

        System.out.format("Final Position: { %s, %s }\n", position.x, position.y);
        System.out.format("Final Dimension: { %s, %s }\n\n`                                                                                                                                                                                                                                                                                                                                                                 ", dimension.x, dimension.y);
        rooms.add(new Room(position, dimension, grid));
        System.out.println(rooms);
    }


    @Override
    public void iterate() {
        tryAddRoom();
    }
}

package grids.algorithms;

public abstract class StepListBasedAlgorithm{
    private AlgorithmStep[] steps;
    public StepListBasedAlgorithm(AlgorithmStep[] steps){
        this.steps = steps;
    }
    private int step_id = 0;

    public final void iterate(){
        AlgorithmStep step = steps[step_id];
        step.iterate();
        if (step.isFinished()) {
            step_id += 1;
        }
    }

    public boolean isFinished(){
        return step_id >= steps.length;
    }
}

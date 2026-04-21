package model;

public class ExecutionStep {
    public int processId;
    public int duration;

    public ExecutionStep(int processId, int duration) {
        this.processId = processId;
        this.duration = duration;
    }
}

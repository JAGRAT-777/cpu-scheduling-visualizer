package model;

public class Process {
    public int id;
    public int arrivalTime;
    public int burstTime;
    public int priority;

    public Process(int id, int at, int bt, int priority) {
        this.id = id;
        this.arrivalTime = at;
        this.burstTime = bt;
        this.priority = priority;
    }
}
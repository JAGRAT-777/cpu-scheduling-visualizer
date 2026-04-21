package scheduler;

import model.Process;
import model.ExecutionStep;
import java.util.*;

public class FCFS {

    public List<ExecutionStep> run(List<Process> processes) {

        processes.sort(Comparator.comparingInt(p -> p.arrivalTime));

        List<ExecutionStep> steps = new ArrayList<>();

        for (Process p : processes) {
            steps.add(new ExecutionStep(p.id, p.burstTime));
        }

        return steps;
    }
}

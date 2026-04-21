package scheduler;

import model.Process;
import model.ExecutionStep;
import java.util.*;

public class SJF {

    public List<ExecutionStep> run(List<Process> processes) {

        processes.sort(Comparator.comparingInt(p -> p.burstTime));

        List<ExecutionStep> steps = new ArrayList<>();

        for (Process p : processes) {
            steps.add(new ExecutionStep(p.id, p.burstTime));
        }

        return steps;
    }
}
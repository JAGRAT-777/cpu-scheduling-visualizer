package scheduler;

import model.Process;
import model.ExecutionStep;
import java.util.*;

public class RoundRobin {

    public List<ExecutionStep> run(List<Process> processes, int quantum) {

        Queue<Process> queue = new LinkedList<>();
        for (Process p : processes) {
            queue.add(new Process(p.id, p.arrivalTime, p.burstTime, p.priority));
        }

        List<ExecutionStep> steps = new ArrayList<>();

        while (!queue.isEmpty()) {

            Process p = queue.poll();

            int runTime = Math.min(quantum, p.burstTime);

            steps.add(new ExecutionStep(p.id, runTime));

            p.burstTime -= runTime;

            if (p.burstTime > 0) {
                queue.add(p);
            }
        }

        return steps;
    }
}

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import model.Process;
import scheduler.*;
import animation.Animator;

import java.util.ArrayList;
import java.util.List;

public class UI {

    public static Pane createUI() {

        Pane root = new Pane();

        // 🏷️ TITLE
        Label title = new Label("CPU Scheduling Visualizer");
        title.setLayoutX(220);
        title.setLayoutY(20);
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // 🔘 BUTTONS
        Button fcfs = new Button("FCFS");
        fcfs.setLayoutX(50);
        fcfs.setLayoutY(70);

        Button sjf = new Button("SJF");
        sjf.setLayoutX(120);
        sjf.setLayoutY(70);

        Button priority = new Button("Priority");
        priority.setLayoutX(190);
        priority.setLayoutY(70);

        Button rr = new Button("Round Robin");
        rr.setLayoutX(280);
        rr.setLayoutY(70);

        // 🎨 STYLE 
        String style = "-fx-font-size: 13px; -fx-background-color: lightblue;";
        fcfs.setStyle(style);
        sjf.setStyle(style);
        priority.setStyle(style);
        rr.setStyle(style);

        // 🔥 BUTTON ACTIONS
        fcfs.setOnAction(e -> runFCFS(root));
        sjf.setOnAction(e -> runSJF(root));
        priority.setOnAction(e -> runPriority(root));
        rr.setOnAction(e -> runRR(root));

        root.getChildren().addAll(title, fcfs, sjf, priority, rr);

        return root;
    }

    // ================= COMMON PROCESS DATA =================

    private static List<Process> getProcesses() {
        List<Process> list = new ArrayList<>();

        // id, arrival, burst, priority
        list.add(new Process(1, 0, 5, 2));
        list.add(new Process(2, 1, 3, 1));
        list.add(new Process(3, 2, 4, 3));
        list.add(new Process(4, 3, 2, 2));

        return list;
    }

    // ================= ALGORITHM RUN METHODS =================

    private static void runFCFS(Pane root) {
        FCFS fcfs = new FCFS();
        Animator.animate(root, fcfs.run(getProcesses()));
    }

    private static void runSJF(Pane root) {
        SJF sjf = new SJF();
        Animator.animate(root, sjf.run(getProcesses()));
    }

    private static void runPriority(Pane root) {
        PriorityScheduler ps = new PriorityScheduler();
        Animator.animate(root, ps.run(getProcesses()));
    }

    private static void runRR(Pane root) {
        RoundRobin rr = new RoundRobin();
        Animator.animate(root, rr.run(getProcesses(), 2)); // quantum = 2
    }
}
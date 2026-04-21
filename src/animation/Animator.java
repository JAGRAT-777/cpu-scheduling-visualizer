package animation;

import javafx.animation.*;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import model.ExecutionStep;

import java.util.*;

public class Animator {

    public static void animate(Pane root, List<ExecutionStep> steps) {

        // clear old
        root.getChildren().removeIf(n -> n instanceof Rectangle || n instanceof Label);

        int x = 50;
        int y = 200;
        int time = 0;

        Timeline timeline = new Timeline();
        Map<Integer, Color> colorMap = new HashMap<>();
        Random rand = new Random();

        Label runningLabel = new Label("Running: ");
        runningLabel.setLayoutX(50);
        runningLabel.setLayoutY(150);
        runningLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        root.getChildren().add(runningLabel);
        for (ExecutionStep step : steps) {

            // assign color per process
            colorMap.putIfAbsent(step.processId,
                    Color.rgb(rand.nextInt(200), rand.nextInt(200), rand.nextInt(200)));

            Color color = colorMap.get(step.processId);

            Rectangle rect = new Rectangle(x, y, 0, 50);
            rect.setFill(color);
            rect.setStroke(Color.BLACK);

            Label label = new Label("P" + step.processId);
            label.setLayoutX(x + 10);
            label.setLayoutY(y + 15);

            root.getChildren().addAll(rect, label);

            double finalWidth = step.duration * 40;

            // start frame
            KeyFrame start = new KeyFrame(
            Duration.seconds(time),
            e -> runningLabel.setText("Running: P" + step.processId),
            new KeyValue(rect.widthProperty(), 0)
            );

            // end frame
            KeyFrame end = new KeyFrame(
                    Duration.seconds(time + step.duration),
                    new KeyValue(rect.widthProperty(), finalWidth)
            );

            timeline.getKeyFrames().addAll(start, end);

            // time label
            Label t = new Label("" + time);
            t.setLayoutX(x);
            t.setLayoutY(y + 60);
            root.getChildren().add(t);

            x += finalWidth;
            time += step.duration;
        }

        Label end = new Label("" + time);
        end.setLayoutX(x);
        end.setLayoutY(y + 60);
        root.getChildren().add(end);

        timeline.play();
    }
}
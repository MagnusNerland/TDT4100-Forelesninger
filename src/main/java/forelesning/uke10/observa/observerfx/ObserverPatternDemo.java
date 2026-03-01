package forelesning.uke10.observa.observerfx;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ObserverPatternDemo extends Application {

    private static final Logger logger = Logger.getLogger(ObserverPatternDemo.class.getName());

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Observer Pattern Demo");

        Label label = new Label("Adjust the slider:");
        Slider slider = new Slider(0, 100, 50);
        Label valueLabel = new Label("Slider value: 50");

        // Observer pattern: the valueLabel observes changes in the slider's value
        slider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                valueLabel.setText("Slider value: " + newValue.intValue());
                logger.log(Level.INFO, "Slider value changed from {0} to {1}", new Object[]{oldValue, newValue});
            }
        });

        Button button = new Button("Click me");
        Label buttonLabel = new Label("Button not clicked");

        // Observer pattern: the buttonLabel observes clicks on the button
        button.setOnAction(event -> {
            buttonLabel.setText("Button clicked");
            logger.log(Level.INFO, "Button was clicked");
        });

        VBox vbox = new VBox(10, label, slider, valueLabel, button, buttonLabel);
        vbox.setPadding(new Insets(20));

        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
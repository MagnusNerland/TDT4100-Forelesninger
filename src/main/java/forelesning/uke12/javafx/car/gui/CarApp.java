package forelesning.uke12.javafx.car.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class CarApp extends Application{
	@Override
	public void start(final Stage primaryStage) throws Exception {
		primaryStage.setTitle("Car");

		/* Hva skjer under:
		 * - Den henter inn og leser en fxmlfil fra omgivelsen sin.
		 * - I fxmlfilen ligger navnet på controlleren
		 * - I controlleren ligger koblingen til Model - Car
		 */
		primaryStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("CarGUI.fxml"))));
		primaryStage.show();
	}
	
	public static void main(final String[] args) {
		Application.launch(args);
	}
}

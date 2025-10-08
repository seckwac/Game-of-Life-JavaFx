package application;
	
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class Main extends Application {
	
	private static final int DIM = 20;
	private static final int ROW = 100;
	private static final int COL = 50;
	
	@Override
	public void start(Stage primaryStage) {
		try {
			CellGrid grid = new CellGrid(ROW, COL, DIM, DIM);
			HBox root = new HBox();
			VBox buttons = new VBox();
			Button start = new Button("start");
			Button stop = new Button("stop");
			
			Label cells = new Label();
			Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.2),
					e -> {
						grid.applyRules();
						cells.setText("Alive cells:" + Integer.valueOf(grid.getAliveCells()).toString());
			}));
			timeline.setCycleCount(Timeline.INDEFINITE);
			start.setOnAction(e -> timeline.play());
			stop.setOnAction(e -> timeline.stop());
		
			buttons.getChildren().addAll(start, stop, cells);
			root.getChildren().addAll(grid, buttons);
			Scene scene = new Scene(root,400,400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
	
	
}

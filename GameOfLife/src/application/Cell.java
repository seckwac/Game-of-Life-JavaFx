package application;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Cell extends Rectangle {

	private boolean status;
	private Color color;
	
	public Cell(int width, int height) {
		super(width, height);
		this.status = false;
		this.color = Color.BLACK;
		setFill(color);
		setStroke(Color.WHITE);
		setStrokeWidth(0.2);
		setOnMouseClicked(e -> changeStatus());
	}
	
	public boolean getStatus() {
		return status;
	}
	
	public Color getColor() {
		return color;
	}
	
	public void changeStatus() {
		if(!status) {
			status = true;
			color = Color.WHITE;
			setFill(Color.WHITE);
		}
		else {
			status = false;
			color = Color.BLACK;
			setFill(Color.BLACK);
		}
	}
	
}

package snake.components;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Food extends GameObject {
	
	
	public Food(int width, int height, int x, int y, Color color) {
		super(width, height, x, y, color);
	}
	
	@Override
	public void draw(GraphicsContext gc) {
		gc.setFill(this.getColor());
		gc.fillOval(getX(), getY(), getWidth(), getHeight());
		gc.fillText("Grape", getX(), getY());
	}
	
}

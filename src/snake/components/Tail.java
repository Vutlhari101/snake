package snake.components;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Tail extends GameObject {
	public Tail(int width, int height, int x, int y, Color color) {
		super(width, height, x, y, color);
	}

	@Override
	public void draw(GraphicsContext gc) {
		gc.fillRect(getX(), getY(), getWidth(), getHeight());
	}
	
}

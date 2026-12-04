package snake.components;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Head extends GameObject {

	public Head(int width, int height, int x, int y, Color color) {
		super(width, height, x, y, color);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void draw(GraphicsContext gc) {
		gc.setFill(this.getColor());
		gc.fillRect(getX(), getY(), getWidth(), getHeight());
		gc.setFill(Color.WHITE);
	    gc.fillText("@", getX() + 20, getY() + 30);
	}

}

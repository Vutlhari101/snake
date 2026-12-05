package snake.components;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Tail extends GameObject {
	private static int sequence = 0;
	private int mySeq = 0;
	public Tail(int width, int height, int x, int y, Color color) {
		super(width, height, x, y, color);
		mySeq = sequence++;
	}

	@Override
	public void draw(GraphicsContext gc) {
		gc.setFill(this.getColor());
		gc.fillRect(getX(), getY(), getWidth() - 5, getHeight() - 5);
		//gc.setFill(Color.BLACK);
	   // gc.fillText(new String(getSeq() + ""), getX() + 20, getY() + 30);
	    System.out.println(getSeq() + "=" + this.getLocation());
	}
	
	public int getSeq() {
		return mySeq + 1;
	}
}

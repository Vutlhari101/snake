package snake.components;

import java.util.ArrayList;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Snake extends GameObject {
	
	private ArrayList<Tail> tail;
	private Head head;
	
	public Snake(int width, int height, int x, int y, Color color) {
		super(width, height, x, y, color);
		//TODO 0: instantiate GO... but GO is abstract, so create Snake head seperately ;
		head = new Head(width, height, x, y, color);
		this.head.setColour(color);
		this.head.setHeight(height);
		this.head.setWidth(width);
		this.head.setX(x);
		this.head.setY(y);
		tail = new ArrayList<Tail>();
	}
	

	private void drawTail(GraphicsContext gc) {
		for(Tail t: tail) {
			t.draw(gc);
		}
	}
	
	private void drawHead(GraphicsContext gc) {
		gc.setFill(this.getColor());
		gc.fillRect(head.getX(), head.getY(), head.getWidth(), head.getHeight());
	}
	
	public void move(int x, int y) {
		if (!tail.isEmpty()) {
		    Tail last = tail.remove(tail.size() - 1);
		    last.setX(this.getX());
		    last.setY(this.getY());
		    tail.add(0, last);
		}
		
		this.setX(this.getX() + x);
		this.setY(this.getY() + y);

	}
	
	@Override
	public void draw(GraphicsContext gc) {
		drawTail(gc);
		drawHead(gc);
		gc.strokeText("Head", getX(), getY());
	}

	public void addTail() {
		
	}
	
}

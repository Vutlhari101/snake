package snake.components;

import java.util.ArrayList;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Snake extends GameObject {
	
	private ArrayList<Tail> tail;
	private Head head;
	private int lastHeadX;
	private int lastHeadY;
	private Status status;
	
	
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
		status = status.ALIVE;
	}
	

	private void drawTail(GraphicsContext gc) {
		for(Tail t: tail) {
			t.draw(gc);
		}
	}
	
	private void drawHead(GraphicsContext gc) {
		//gc.setFill(head.getColor());
		//gc.fillRect(head.getX(), head.getY(), head.getWidth(), head.getHeight());
		head.draw(gc);
	}
	
	public void moveFoundFood(int x, int y) {
		if(status == status.DEAD) {
			System.err.println("You died, sorry, can't move");
			return;
		}
		
		lastHeadX = head.getX();
		lastHeadY = head.getY();
		
		if (!tail.isEmpty()) {
		    Tail last = tail.remove(tail.size() - 1);
		    last.setX(head.getX());
		    last.setY(head.getY());
		    tail.add(0, last);
		}
		
		addTail();
		
		//actually move head now
		head.setX(head.getX() + x);
		head.setY(head.getY() + y);
		if(isTailCollision(head.getX(), head.getY())) {
			status = status.DEAD;
		}
	}
	
	public void moveNoFood(int x, int y) {
		if(status == status.DEAD) {
			System.err.println("You died, sorry, can't move");
			return;
		}
		
		if (!tail.isEmpty()) {
		    Tail last = tail.remove(tail.size() - 1);
		    last.setX(head.getX());
		    last.setY(head.getY());
		    tail.add(0, last);
		}
		
		head.setX(head.getX() + x);
		head.setY(head.getY() + y);
		if(isTailCollision(head.getX(), head.getY())) {
			status = status.DEAD;
			head.setColour(Color.RED);
			for(Tail t: tail) {
				t.setColour(Color.RED);
			}
		}
	}
	
	public void move(int x, int y) {
		lastHeadX = head.getX();
		lastHeadY = head.getY();
		
		if (!tail.isEmpty()) {
		    Tail last = tail.remove(tail.size() - 1);
		    last.setX(this.getX());
		    last.setY(this.getY());
		    tail.add(0, last);
		}
		
		head.setX(head.getX() + x);
		head.setY(head.getY() + y);
		
	}
	
	@Override
	public void draw(GraphicsContext gc) {
		drawTail(gc);
		drawHead(gc);
	}

	public void addTail() {
		Tail newTail = new Tail(this.getWidth(), this.getHeight() - 10, lastHeadX, lastHeadY, Color.LIGHTGREEN);
		tail.add(newTail);
	}


	public Head getHead() {
		return head;
	}
	
	public ArrayList<Tail> getTail(){
		return this.tail;
	}
	
	private boolean isTailCollision(int x, int y) {
		for(Tail t: this.tail) {
			if(t.isSameLocation(x, y)) {
				System.err.println("Tail collision!");
				return true;
			}
		}
		return false;
	}
	
	public Status getStatus() {
		return this.status;
	}
	
	public boolean isAlive() {
		return this.status == Status.ALIVE;
	}
}

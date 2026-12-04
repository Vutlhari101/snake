package snake.components;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class GameObject {
	//member variables
	private int width;
	private int height;
	private int x;
	private int y;
	private Color color;
	
	public GameObject(int width, int height, int x, int y, Color color) {
		this.width = width;
		this.height = height;
		this.x = x;
		this.y = y;
		this.color = color;
	}
	
	//modifiers
	public void setWidth(int width) {
		this.width = width;
	}
	
	public void setHeight(int height) {
		this.height = height;
	}
	
	public void setX(int x) {
		this.x = x;
	}
	
	public void setY(int y) {
		this.y = y;
	}
	
	public void setColour(Color color) {
		this.color = color;
	}
	
	//getters
	public int getWidth() {
		return this.width;
	}
	
	//public Integer[] getLocation() {
		//Integer[] location = {this.getX(), this.getY()};
	//	return location;
	//}
	
	public String getLocation() {
		return new String(this.getX() + ";" + this.getY());
	}
	
	private String normalizeCoordinate(int x, int y) {
		return new String(x + ";" + y);
	}
	
	public boolean isSameLocation(int dx, int dy) {
		String coord = normalizeCoordinate(dx, dy);
		return coord.equals(getLocation());
	}
	
	public int getHeight() {return this.height;}
	public int getX() {return this.x;}
	public int getY() {return this.y;}
	public Color getColor() {return this.color;}
	
	//drawing stuff
	public abstract void draw(GraphicsContext gc);
	

}

package snake.components;

import java.util.Random;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Board extends Canvas {
	private GraphicsContext gc = this.getGraphicsContext2D();
	private Snake snake;
	private int HEAD_WIDTH = 50;
	private int HEAD_HEIGHT = 50;
	private int FOOD_SIZE = 50;
	private int x_limit;
	private int y_limit;
	private int velocity = HEAD_HEIGHT; 
	private Food food;
	private int TILE_SIZE = 50;
	
	
	private void clearBoard() {
		gc.setFill(Color.BLACK);
		gc.fillRect(0, 0, this.getWidth(), this.getHeight());
		gc.setFill(Color.WHITE);
	
		
	}
	
	//set size
	public Board(int width, int height) {
		this.setHeight(height);
		this.setWidth(width);
	
		
		 clearBoard();
		 
		 //create grid
		 drawGrid();
		 
		//initialize head position
		Random random = new Random();
		x_limit = width - HEAD_WIDTH;
		y_limit= height - HEAD_HEIGHT;
		
		int cols = width / TILE_SIZE;
		int rows = height / TILE_SIZE;
		
		int x = random.nextInt(cols) * TILE_SIZE;  
		int y = random.nextInt(rows) * TILE_SIZE;
		
		
		
		snake = new Snake(HEAD_WIDTH, HEAD_HEIGHT, x, y, Color.BLUE);
		
		int fx = random.nextInt(cols) * TILE_SIZE;
		int fy = random.nextInt(rows) * TILE_SIZE;
		while(fx == x && fy == y) {
			fx = random.nextInt(cols) * TILE_SIZE;
			fy = random.nextInt(rows) * TILE_SIZE;
		}
		food = new Food(FOOD_SIZE, FOOD_SIZE, fx, fy, Color.PURPLE);
		snake.draw(gc);
		food.draw(gc);
		getCoordinates();
	}
	
	private void drawGrid() {
		gc.setStroke(Color.ANTIQUEWHITE);
		gc.setLineWidth(1);
		 
		//vertical
		for (int x = 0; x <= this.getWidth(); x += HEAD_WIDTH) {
			gc.strokeLine(x, 0, x, this.getHeight());
		}
		 
		for (int y = 0; y <= this.getHeight(); y += HEAD_HEIGHT) {
			gc.strokeLine(0, y, this.getWidth(), y);
		}
	}

	private boolean validX(int x) {
		return !(x < 0 || x > x_limit);
	}
	
	
	public void moveLeft() {
		if(validX(snake.getX() - velocity)) {
			snake.move(-velocity, 0);
			if(isFoodCollision()) {
				//need to add a point + increment tail on snake
				
			}
			refreshBoard();
		}else {
			System.err.println("Out of bounds");
		}
		
	}
	
	public void moveRight() {
		if(validX(snake.getX() + velocity)) {
			snake.move(velocity, 0);
			if(isFoodCollision()) {
				
			}
			refreshBoard();
		}else {
			System.err.println("Out of bounds");
		}
	}
	
	public void moveUp() {
		if(validY(snake.getY() - velocity)) {
			snake.move(0, -velocity);
			if(isFoodCollision()) {
				
			}
			refreshBoard();
		}else {
			System.err.println("Out of bounds");
		}
	}
	
	private boolean validY(int y) {
		return !(y < 0 || y > y_limit);
	}

	public void moveDown() {
		if(validY(snake.getY() + velocity)) {
			snake.move(0, velocity);
			if(isFoodCollision()) {
				//TODO 1: make tail grow
				
				
				
				//TODO 2: redraw food elsewhere
				
				
			}
			refreshBoard();
		}else {
			System.err.println("Out of bounds");
		}
	}
	
	public void getCoordinates() {
		System.out.format("x: %d\ty: %d\n", snake.getX(), snake.getY());
	}
	
	/**
	 * Refreshes board when data changes 
	 */
	private void refreshBoard() {
		clearBoard();
		drawGrid();
		snake.draw(gc);
		food.draw(gc);
	}
	
	private boolean isFoodCollision() {
		return snake.getLocation().equals(food.getLocation());
			
	}
	
	private void randomFoodLocationGenerator() {
		int cols = (int)(this.getWidth()) / TILE_SIZE;
		int rows = (int)(this.getHeight()) / TILE_SIZE;
		
		Random random = new Random();
		
		int fx = random.nextInt(cols) * TILE_SIZE;
		int fy = random.nextInt(rows) * TILE_SIZE;
		while(snake.isSameLocation(fx, fy)) {
			fx = random.nextInt(cols) * TILE_SIZE;
			fy = random.nextInt(rows) * TILE_SIZE;
		}
		
		food.setX(fx);
		food.setY(fy);
	}
}

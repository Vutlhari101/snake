package snake.components;

import java.util.Random;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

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
	private int score = 0;
	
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
		// drawGrid();
		 
		//initialize head position
		Random random = new Random();
		x_limit = width - HEAD_WIDTH;
		y_limit= height - HEAD_HEIGHT;
		
		int cols = width / TILE_SIZE;
		int rows = height / TILE_SIZE;
		
		int x = random.nextInt(cols) * TILE_SIZE;  
		int y = random.nextInt(rows) * TILE_SIZE;
		
		
		
		snake = new Snake(HEAD_WIDTH, HEAD_HEIGHT, x, y, Color.DARKGREEN);
		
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
		if(validX(snake.getHead().getX() - velocity)) {
			handleCollision(-velocity, 0);
			refreshBoard();
		}else {
			System.err.println("Out of bounds");
		}
		
	}
	
	public void moveRight() {
		if(validX(snake.getHead().getX() + velocity)) {
			handleCollision(velocity, 0);
			refreshBoard();
		}else {
			System.err.println("Out of bounds");
		}
	}
	
	public void moveUp() {
		if(validY(snake.getHead().getY() - velocity)) {
			handleCollision(0, -velocity);
			refreshBoard();
		}else {
			System.err.println("Out of bounds");
		}
	}
	
	private boolean validY(int y) {
		return !(y < 0 || y > y_limit);
	}

	public void moveDown() {
		if(validY(snake.getHead().getY() + velocity)) {
			handleCollision(0, velocity);
			refreshBoard();
		}else {
			System.err.println("Out of bounds");
		}
	}
	
	public void getCoordinates() {
		System.out.format("x: %d\ty: %d\n", snake.getHead().getX(), snake.getHead().getY());
	}
	
	/**
	 * Refreshes board when data changes 
	 */
	private void refreshBoard() {
		clearBoard();
		//drawGrid();
		snake.draw(gc);
		food.draw(gc);
		drawScore();
	}
	
	private boolean isFoodCollision() {
		return snake.getHead().getLocation().equals(food.getLocation());
			
	}
	
	private void randomFoodLocationGenerator() {
		int cols = (int)(this.getWidth()) / TILE_SIZE;
		int rows = (int)(this.getHeight()) / TILE_SIZE;
		boolean isValidSpace = false;
		int maxHoles = cols * rows;
		
		int checkattempts = maxHoles * 2;
		checkattempts -= 1; //minus head position
		checkattempts = checkattempts - snake.getTail().size();
		
		Random random = new Random();
		
		int fx = random.nextInt(cols) * TILE_SIZE;
		int fy = random.nextInt(rows) * TILE_SIZE;
		while(!isValidSpace && checkattempts > 0) { //have check attempt so we dont loop forever when theres no space on the board
			checkattempts -= 1;
			isValidSpace = true;
			
			if(snake.getHead().isSameLocation(fx, fy)) {
				isValidSpace = false;
			}
			
			if(isValidSpace) {
				for(Tail t: snake.getTail()) { //check that it's not imposing on the tail
					if(t.isSameLocation(fx, fy)) {
						isValidSpace = false; //collision found
						break;
					}
				}
			}
			
			if(!isValidSpace) {
				fx = random.nextInt(cols) * TILE_SIZE;
				fy = random.nextInt(rows) * TILE_SIZE;
			}
		}
		
		food.setX(fx);
		food.setY(fy);
	}
	
	private void handleCollision(int x, int y) {
		if(isFoodCollision()) {
			System.err.println("Food Found!");
			
			//TODO 1: redraw food elsewhere
			randomFoodLocationGenerator();
			
			//TODO 2: make tail grow
			/**
			 * for this, since we have already moved to the position and identified we share the same location as 
			 * the food object, food object has already been relocated. 
			 * We need to find a way to increase the length of th snake, at the same time, removing the last tail 
			 * piece to show the illusion of movement... but how? do I remove the last piece of the tail?
			 * but doing so makes the snake shorter. Does it??
			 * if we take the last head position and put it into the tail queue, then the head moves to where
			 * the food item was. but this keeps the snake length the same.
			 * 
			 * so the solution is to keep the current tail piece, and also convert the prev head position to be part of the tail.
			 * so we only need to remove the last piece of the tail when we dont find a food trail.
			 */
			
			snake.moveFoundFood(x, y);
			score++;
		}else {
			snake.moveNoFood(x, y);
		}
	}
	
	private void drawScore() {
		
		if(snake.isAlive()) {
			gc.setStroke(Color.WHITE);
			Font resetVal = gc.getFont();
			gc.setFont(Font.font(35));
			gc.strokeText(new String("Score: " + this.score), 20, 40);
			gc.setFont(resetVal);
		}else {
			gc.setStroke(Color.WHITE);
			Font resetVal = gc.getFont();
			gc.setFont(Font.font(35));
			gc.strokeText(new String("You DIED ;[\nScore: " + this.score +
					"\nR - Restart\nQ - Exit Game"), 20, 40);
			gc.setFont(resetVal);
		}
	}
	
	public int getScore() {
		return this.score;
	}
	
	public boolean isActive() {
		return snake.isAlive();
	}
}

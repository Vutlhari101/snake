import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import snake.components.Board;

public class Main extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		Board board = new Board(600, 600);
		VBox root = new VBox(board);
		Scene scene = new Scene(root);
		scene.setOnKeyPressed(e -> {
			switch(e.getCode()) {
			case UP:{
				System.out.println("Up");
				board.moveUp();
				board.getCoordinates();
				break;
			}
			case DOWN:{
				System.out.println("Down");
				board.moveDown();
				board.getCoordinates();
				break;
			}
			case LEFT:{
				System.out.println("Left");
				board.moveLeft();
				board.getCoordinates();
				break;
			}
			case RIGHT:{
				System.out.println("Right");
				board.moveRight();
				board.getCoordinates();
				break;
			}
			default: {
				System.out.println("Invalid");
			}
			}
		});
		
		primaryStage.setScene(scene);
		primaryStage.setTitle("Snake");
		primaryStage.show();
		
	}

}

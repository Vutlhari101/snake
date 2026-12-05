import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import snake.components.Board;

public class Main extends Application {

	private Board board;
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		board = new Board(600, 600);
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
			case R:{
				if(!board.isActive()) {
					System.out.println("Restart");
					board = new Board(600, 600);
					root.getChildren().set(0, board);
				}else {
					System.err.println("Cant, you're mid game");
				}
				
				break;
			}
			case Q:{
				System.out.println("Exit Success");
				Platform.exit();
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

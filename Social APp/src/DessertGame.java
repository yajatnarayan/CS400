GNU nano 6.2                               DessertGame.java *
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.application.Platform;
import java.util.Random;

public class DessertGame extends Application {

  private Label scoreLabel;

  @Override
  public void start(final Stage stage) {
    BorderPane root = new BorderPane();
    scoreLabel = new Label("Score: 0");
    root.setTop(scoreLabel);

    BorderPane.setMargin(scoreLabel, new javafx.geomet
        Scene scene = new Scene(root, 640, 480);
    stage.setTitle("DessertGame");
    stage.setScene(scene);
    stage.show();
  }

  public static void main(String[] args) {
    Application.launch(args);
  }

}



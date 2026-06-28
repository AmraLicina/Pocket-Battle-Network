import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.StartView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        StartView root = new StartView();

        Scene scene = new Scene(root, 1280, 720);

        stage.setScene(scene);
        stage.setTitle("Pokemon Start Screen");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import src.ui.StartView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        StartView root = new StartView();

        Scene scene = new Scene(root, 1280, 720);

        stage.setScene(scene);
        stage.setTitle("Pokemon Start Screen");
        stage.getIcons().add(new Image("file:resources/app_icon/icon.png"));
        MusicManager.play("resources/sounds/menu_music.wav");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import ui.MusicManager;
// import model.Pokedex;
// import ui.BattleView;
import ui.StartView;
import network.Client;
// import ui.BattleController;
// import model.Pokemon;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception{
        Client client = new Client();

        StartView root = new StartView(client);
        Scene scene = new Scene(root, 1280, 720);

        stage.setScene(scene);
        stage.setTitle("Pocket Battle");
        stage.getIcons().add(new Image("file:resources/app_icon/icon.png"));
        MusicManager.play("resources/sounds/menu_music.wav");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
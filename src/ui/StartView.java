package ui;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.util.Duration;
import network.Client;

public class StartView extends StackPane {

    private final Image frame1;
    private final Image frame2;
    private final ImageView background;
    private final Client client;

    private boolean toggle = false;

    public StartView(Client client) {
        this.client = client;
        javafx.scene.media.AudioClip clickSound = new javafx.scene.media.AudioClip(
            new java.io.File("resources/sounds/start_button_click_sound.mp3").toURI().toString()
        );

        javafx.scene.media.AudioClip buttonSound = new javafx.scene.media.AudioClip(
            new java.io.File("resources/sounds/generic_button_sound.mp3").toURI().toString()
        );

        frame1 = new Image("file:resources/ui/background_frame1.png");
        frame2 = new Image("file:resources/ui/background_frame2.png");

        background = new ImageView(frame1);

        background.fitWidthProperty().bind(widthProperty());
        background.fitHeightProperty().bind(heightProperty());
        background.setPreserveRatio(false);

        getChildren().add(background);

        //Titel
        Image titleImage = new Image("file:resources/ui/title.png");
        ImageView titleView = new ImageView(titleImage);
        titleView.fitWidthProperty().bind(widthProperty().multiply(0.56));
        titleView.setPreserveRatio(true);

        TranslateTransition floatAnim = new TranslateTransition(Duration.seconds(1.5), titleView);
        floatAnim.setByY(-10);
        floatAnim.setAutoReverse(true);
        floatAnim.setCycleCount(Timeline.INDEFINITE);
        floatAnim.play();

        //Schriftart
        Font pixelFont = Font.loadFont("file:resources/fonts/PressStart2P.ttf", 16);
        Font pixelFontLarge = Font.loadFont("file:resources/fonts/PressStart2P.ttf", 24);

        //START Button
        Text startBtnShadow = new Text("START");
        startBtnShadow.setFont(pixelFontLarge);
        startBtnShadow.setFill(Color.BLACK);
        startBtnShadow.setStroke(Color.BLACK);
        startBtnShadow.setStrokeWidth(6);

        Text startBtn = new Text("START");
        startBtn.setFont(pixelFontLarge);
        startBtn.setFill(Color.WHITE);

        StackPane startStack = new StackPane(startBtnShadow, startBtn);

        //QUIT Button
        Text quitBtnShadow = new Text("QUIT");
        quitBtnShadow.setFont(pixelFontLarge);
        quitBtnShadow.setFill(Color.BLACK);
        quitBtnShadow.setStroke(Color.BLACK);
        quitBtnShadow.setStrokeWidth(6);

        Text quitBtn = new Text("QUIT");
        quitBtn.setFont(pixelFontLarge);
        quitBtn.setFill(Color.WHITE);

        StackPane quitStack = new StackPane(quitBtnShadow, quitBtn);

        //Pfeile
        Text arrowStart = new Text(">");
        arrowStart.setFont(pixelFont);
        arrowStart.setFill(Color.WHITE);

        Text arrowQuit = new Text(">");
        arrowQuit.setFont(pixelFont);
        arrowQuit.setFill(Color.WHITE);

        TranslateTransition arrowAnimStart = new TranslateTransition(Duration.seconds(0.5), arrowStart);
        arrowAnimStart.setByX(5);
        arrowAnimStart.setAutoReverse(true);
        arrowAnimStart.setCycleCount(Timeline.INDEFINITE);
        arrowAnimStart.play();

        TranslateTransition arrowAnimQuit = new TranslateTransition(Duration.seconds(0.5), arrowQuit);
        arrowAnimQuit.setByX(5);
        arrowAnimQuit.setAutoReverse(true);
        arrowAnimQuit.setCycleCount(Timeline.INDEFINITE);
        arrowAnimQuit.play();

        //Unsichtbare Platzhalter
        Text invisibleStart = new Text(">");
        invisibleStart.setFont(pixelFont);
        invisibleStart.setFill(Color.TRANSPARENT);

        Text invisibleQuit = new Text(">");
        invisibleQuit.setFont(pixelFont);
        invisibleQuit.setFill(Color.TRANSPARENT);

        // Zeilen
        HBox startRow = new HBox(10, arrowStart, startStack);
        startRow.setAlignment(javafx.geometry.Pos.CENTER);

        HBox quitRow = new HBox(10, invisibleQuit, quitStack);
        quitRow.setAlignment(javafx.geometry.Pos.CENTER);

        //Hover Events
        startBtn.setOnMouseEntered(e -> {
            startRow.getChildren().set(0, arrowStart);
            quitRow.getChildren().set(0, invisibleQuit);
        });

        quitBtn.setOnMouseEntered(e -> {
            quitRow.getChildren().set(0, arrowQuit);
            startRow.getChildren().set(0, invisibleStart);
        });

        //  Klick Events
        startBtn.setOnMouseClicked(e -> {
            clickSound.play();
            CharacterSelectView characterSelect = new CharacterSelectView(client);
            getScene().setRoot(characterSelect);
        });

        quitBtn.setOnMouseClicked(e -> {
            System.exit(0);
        });

        //Layout
        VBox center = new VBox(30, titleView, startRow, quitRow);
        center.setAlignment(javafx.geometry.Pos.CENTER);
        center.setTranslateY(-140);
        getChildren().add(center);

        startAnimation();
    }

    private void startAnimation() {

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(500), e -> {
                    toggle = !toggle;
                    background.setImage(toggle ? frame1 : frame2);
                })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}
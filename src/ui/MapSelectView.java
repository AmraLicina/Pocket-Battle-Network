package ui;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.application.Platform;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

import network.Client;
import model.Pokedex;
import model.Pokemon;

public class MapSelectView extends Pane {
    private static final String SERVER_IP = "172.20.10.2";

    private final javafx.scene.media.AudioClip buttonSound = new javafx.scene.media.AudioClip(
        new java.io.File("resources/sounds/generic_button_sound.mp3").toURI().toString()
    );

    private static final String BASE = "file:resources/map_select/";

    private static final double IMAGE_WIDTH = 320;
    // private static final double IMAGE_HEIGHT = 180;

    private final Client client;
    private final String[] teamIds;

    private static class MapSlot {
        final String id;
        final double x, y, w, h;
        Rectangle darkOverlay;
        ImageView confirmButton;
        boolean selected = false;

        MapSlot(String id, double x, double y, double w, double h) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }
    }

    private final List<MapSlot> mapSlots = new ArrayList<>();
    private MapSlot selectedMap = null;

    private ImageView background;

    private Image buttonNormal;
    private Image buttonPressed;

    public MapSelectView(Client client, String[] teamIds) {
        this.client = client;
        this.teamIds = teamIds;

        Image bgImage = new Image(BASE + "map_select_screen.png");
        background = new ImageView(bgImage);
        background.setPreserveRatio(true);
        background.fitWidthProperty().bind(widthProperty());
        getChildren().add(background);

        buttonNormal = new Image(BASE + "button.png");
        buttonPressed = new Image(BASE + "button_pressed.png");

        defineMapSlots();

        for (MapSlot slot : mapSlots) {
            addMapSlotToScreen(slot);
        }
    }

    private void defineMapSlots() {

        double w = 76, h = 40;

        mapSlots.add(new MapSlot("beach", 17, 58, w, h));
        mapSlots.add(new MapSlot("aquarium", 121, 58, w, h));
        mapSlots.add(new MapSlot("snow", 225, 58, w, h));
        mapSlots.add(new MapSlot("lava", 17, 115, w, h));
        mapSlots.add(new MapSlot("city", 121, 115, w, h));
        mapSlots.add(new MapSlot("forest", 225, 115, w, h));
    }

    private void addMapSlotToScreen(MapSlot slot) {

        // Unsichtbare Klickfläche über der Map
        Rectangle clickArea = new Rectangle();
        clickArea.setFill(Color.TRANSPARENT);
        clickArea.widthProperty().bind(widthProperty().multiply(slot.w / IMAGE_WIDTH));
        clickArea.heightProperty().bind(widthProperty().multiply(slot.h / IMAGE_WIDTH));
        clickArea.xProperty().bind(widthProperty().multiply(slot.x / IMAGE_WIDTH));
        clickArea.yProperty().bind(widthProperty().multiply(slot.y / IMAGE_WIDTH));

        // Schwarzes Overlay (anfangs unsichtbar)
        Rectangle darkOverlay = new Rectangle();
        darkOverlay.setFill(Color.rgb(0, 0, 0, 0.5));
        darkOverlay.setMouseTransparent(true);
        darkOverlay.setVisible(false);
        darkOverlay.widthProperty().bind(clickArea.widthProperty());
        darkOverlay.heightProperty().bind(clickArea.heightProperty());
        darkOverlay.xProperty().bind(clickArea.xProperty());
        darkOverlay.yProperty().bind(clickArea.yProperty());

        slot.darkOverlay = darkOverlay;

        // Bestätigen-Button
        ImageView confirmButton = new ImageView(buttonNormal);
        confirmButton.setMouseTransparent(false);
        confirmButton.setVisible(false);
        confirmButton.fitWidthProperty().bind(widthProperty().multiply(20.0 / IMAGE_WIDTH));
        confirmButton.setPreserveRatio(true);

        confirmButton.xProperty().bind(
                clickArea.xProperty()
                        .add(clickArea.widthProperty().divide(2))
                        .subtract(confirmButton.fitWidthProperty().divide(2))
        );
        confirmButton.yProperty().bind(
                clickArea.yProperty()
                        .add(clickArea.heightProperty().divide(2))
                        .subtract(confirmButton.fitWidthProperty().divide(2))
        );

        slot.confirmButton = confirmButton;

        getChildren().addAll(clickArea, darkOverlay, confirmButton);

        // Klick auf die Map: Auswahl setzen
        clickArea.setOnMouseClicked(e -> selectMap(slot));

        // Klick auf den Bestätigen-Button
        confirmButton.setOnMousePressed(e -> {
            confirmButton.setImage(buttonPressed);
            e.consume();
        });
        confirmButton.setOnMouseClicked(e -> {
            confirmButton.setImage(buttonNormal);
            onMapConfirmed(slot);
            e.consume();
        });
    }

    private void selectMap(MapSlot slot) {

        buttonSound.play();

        if (selectedMap != null && selectedMap != slot) {
            selectedMap.selected = false;
            selectedMap.darkOverlay.setVisible(false);
            selectedMap.confirmButton.setVisible(false);
        }

        slot.selected = true;
        slot.darkOverlay.setVisible(true);
        slot.confirmButton.setVisible(true);

        selectedMap = slot;
    }

   private void onMapConfirmed(MapSlot slot) {
        System.out.println("Bestätigungsbutton wurde geklickt.");
        buttonSound.play();
        System.out.println("Map bestätigt: " + slot.id);

        new Thread(() -> {
            try {
                if (!client.isConnected()) {
                    client.connect(SERVER_IP, 8877);
                }

                if (!client.isConnected()) {
                    System.out.println("Keine Verbindung zum Server.");
                    return;
                }

                Platform.runLater(() -> {
                    Pokemon player = Pokedex.getPokemonById(teamIds[0]);

                    // Nur ein unsichtbarer Platzhalter bis zum ersten BattleState
                    Pokemon enemy = Pokedex.getPokemonById("fire1");

                    BattleController controller = new BattleController(client);

                    BattleView battleView = new BattleView(
                        slot.id,
                        player,
                        enemy,
                        controller
                    );

                    battleView.hideEnemyUntilState();

                    controller.setView(battleView);
                    client.setBattleController(controller);

                    getScene().setRoot(battleView);

                    client.sendTeam(teamIds);
                });

            } catch (Exception exception) {
                exception.printStackTrace();

                Platform.runLater(() ->
                    System.out.println("Verbindung zum Server fehlgeschlagen.")
                );
            }
        }).start();
    }
}
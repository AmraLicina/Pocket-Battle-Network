package ui;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import javafx.scene.text.Text;
import javafx.scene.text.Font;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Pokemon;
import model.Pokedex;
import model.Attack;
import network.Client;

public class CharacterSelectView extends Pane {
    private final Client client;

    private final javafx.scene.media.AudioClip buttonSound = new javafx.scene.media.AudioClip(
        new java.io.File("resources/sounds/generic_button_sound.mp3").toURI().toString()
    );

    private static final int MAX_SELECTION = 3;
    private static final String BASE = "file:resources/";

    private static final double IMAGE_WIDTH = 320;
    // private static final double IMAGE_HEIGHT = 180;

    private ImageView infoPanel;

    private Pane infoBox;
    private ImageView infoSprite;
    private Text nameText;
    private Text typeText;
    private Text hpText;
    private Text energyText;
    private Text speedText;
    private Text attack1Text;
    private Text attack2Text;
    private Text attack3Text;
    private Text attack4Text;    

    private static class PokemonSlot {
        final String id;
        final String type;
        final double x, y;
        final double w, h;
        Rectangle clickArea;
        Rectangle highlight;
        boolean selected = false;

        PokemonSlot(String id, String type, double x, double y, double w, double h) {
            this.id = id;
            this.type = type;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }
    }

    private final List<PokemonSlot> slots = new ArrayList<>();
    private final List<PokemonSlot> selectedSlots = new ArrayList<>();

    private final double[][] circlePositions = {
            {107, 156},
            {159, 156},
            {211, 156}
    };

    private final Map<Integer, ImageView> circleSprites = new HashMap<>();
    private final Map<Integer, Timeline> circleAnimations = new HashMap<>();

    private ImageView background;
    private ImageView readyButton;

    public CharacterSelectView(Client client) {
        this.client = client;

        Image bgImage = new Image(BASE + "character_select/character_select_screen.png");
        background = new ImageView(bgImage);
        background.setPreserveRatio(true);
        background.fitWidthProperty().bind(widthProperty());
        getChildren().add(background);

        defineSlots();

        for (PokemonSlot slot : slots) {
            addSlotToScreen(slot);
        }

        setupReadyButton();
        setupInfoBox();
    }

    private void defineSlots() {

        double w = 19.5, h = 19.5;

        slots.add(new PokemonSlot("grass1", "grass", 79.0, 41, w, h));
        slots.add(new PokemonSlot("grass2", "grass", 98.5, 41, w, h));
        slots.add(new PokemonSlot("grass3", "grass", 118.0, 41, w, h));
        slots.add(new PokemonSlot("grass4", "grass", 137.5, 41, w, h));

        slots.add(new PokemonSlot("fire1", "fire", 162.0, 41, w, h));
        slots.add(new PokemonSlot("fire2", "fire", 181.5, 41, w, h));
        slots.add(new PokemonSlot("fire3", "fire", 201.0, 41, w, h));
        slots.add(new PokemonSlot("fire4", "fire", 220.5, 41, w, h));

        slots.add(new PokemonSlot("water1", "water", 79.0, 72, w, h));
        slots.add(new PokemonSlot("water2", "water", 98.5, 72, w, h));
        slots.add(new PokemonSlot("water3", "water", 118.0, 72, w, h));
        slots.add(new PokemonSlot("water4", "water", 137.5, 72, w, h));

        slots.add(new PokemonSlot("dark1", "dark", 162.0, 72, w, h));
        slots.add(new PokemonSlot("dark2", "dark", 181.5, 72, w, h));
        slots.add(new PokemonSlot("dark3", "dark", 201.0, 72, w, h));
        slots.add(new PokemonSlot("dark4", "dark", 220.5, 72, w, h));

        slots.add(new PokemonSlot("fairy1", "fairy", 121.0, 103, w, h));
        slots.add(new PokemonSlot("fairy2", "fairy", 140.5, 103, w, h));
        slots.add(new PokemonSlot("fairy3", "fairy", 160.0, 103, w, h));
        slots.add(new PokemonSlot("fairy4", "fairy", 179.5, 103, w, h));
    }

    private void addSlotToScreen(PokemonSlot slot) {

        Rectangle clickArea = new Rectangle();
        clickArea.setFill(Color.TRANSPARENT);
        clickArea.widthProperty().bind(widthProperty().multiply(slot.w / IMAGE_WIDTH));
        clickArea.heightProperty().bind(widthProperty().multiply(slot.h / IMAGE_WIDTH));
        clickArea.xProperty().bind(widthProperty().multiply(slot.x / IMAGE_WIDTH));
        clickArea.yProperty().bind(widthProperty().multiply(slot.y / IMAGE_WIDTH));

        slot.clickArea = clickArea;

        Rectangle highlight = new Rectangle();
        highlight.setFill(Color.TRANSPARENT);
        highlight.setStroke(Color.WHITE);
        highlight.setStrokeWidth(5);
        highlight.setMouseTransparent(true);
        highlight.setVisible(false);
        highlight.widthProperty().bind(clickArea.widthProperty());
        highlight.heightProperty().bind(clickArea.heightProperty());
        highlight.xProperty().bind(clickArea.xProperty());
        highlight.yProperty().bind(clickArea.yProperty());

        slot.highlight = highlight;

        getChildren().addAll(highlight, clickArea);

        clickArea.setOnMouseEntered(e -> {
            highlight.setVisible(true);
            showPokemonInfo(slot);
        });

        clickArea.setOnMouseExited(e -> {
            highlight.setVisible(slot.selected);
            infoBox.setVisible(false);
        });

        clickArea.setOnMouseClicked(e -> toggleSelection(slot));
    }

    private void toggleSelection(PokemonSlot slot) {

        buttonSound.play();

        if (slot.selected) {
            slot.selected = false;
            slot.highlight.setVisible(false);
            selectedSlots.remove(slot);
            repositionCircles();
            return;
        }

        if (selectedSlots.size() >= MAX_SELECTION) {
            return;
        }

        slot.selected = true;
        slot.highlight.setVisible(true);
        selectedSlots.add(slot);
        placeOnCircle(slot, selectedSlots.size() - 1);
    }

    private void placeOnCircle(PokemonSlot slot, int circleIndex) {

        Image pose1 = new Image(BASE + "pokemon/" + slot.type + "/" + slot.id + "/" + slot.id + "_pose1.png");
        Image pose2 = new Image(BASE + "pokemon/" + slot.type + "/" + slot.id + "/" + slot.id + "_pose2.png");

        ImageView circleSprite = new ImageView(pose1);
        circleSprite.fitWidthProperty().bind(widthProperty().multiply(35.0 / IMAGE_WIDTH));
        circleSprite.setPreserveRatio(true);

        double[] pos = circlePositions[circleIndex];
        circleSprite.xProperty().bind(
                widthProperty().multiply(pos[0] / IMAGE_WIDTH).subtract(circleSprite.fitWidthProperty().divide(2))
        );
        circleSprite.yProperty().bind(
            widthProperty().multiply(pos[1] / IMAGE_WIDTH)
                .subtract(circleSprite.fitWidthProperty().divide(2))
                .subtract(widthProperty().multiply(15.0 / IMAGE_WIDTH))
        );

        Timeline idleAnim = new Timeline(
                new KeyFrame(Duration.millis(400), e -> circleSprite.setImage(pose1)),
                new KeyFrame(Duration.millis(800), e -> circleSprite.setImage(pose2))
        );
        idleAnim.setCycleCount(Animation.INDEFINITE);
        idleAnim.play();

        circleSprites.put(circleIndex, circleSprite);
        circleAnimations.put(circleIndex, idleAnim);

        getChildren().add(circleSprite);
    }

    private void removeFromCircle(int circleIndex) {
        ImageView sprite = circleSprites.remove(circleIndex);
        Timeline anim = circleAnimations.remove(circleIndex);

        if (anim != null) anim.stop();
        if (sprite != null) getChildren().remove(sprite);
    }

    private void repositionCircles() {
        List<Integer> oldIndices = new ArrayList<>(circleSprites.keySet());
        for (int i : oldIndices) {
            removeFromCircle(i);
        }

        for (int i = 0; i < selectedSlots.size(); i++) {
            placeOnCircle(selectedSlots.get(i), i);
        }
    }

    private void setupReadyButton() {

        Image readyNormal = new Image(BASE + "character_select/ready_button.png");
        Image readyPressedImg = new Image(BASE + "character_select/ready_button_pressed.png");

        readyButton = new ImageView(readyNormal);
        readyButton.fitWidthProperty().bind(widthProperty().multiply(60.0 / IMAGE_WIDTH));
        readyButton.setPreserveRatio(true);

        readyButton.xProperty().bind(widthProperty().multiply(0.77));
        readyButton.yProperty().bind(heightProperty().multiply(0.80));

        readyButton.setOnMousePressed(e -> readyButton.setImage(readyPressedImg));
        readyButton.setOnMouseReleased(e -> {
            readyButton.setImage(readyNormal);
            onReadyClicked();
        });

        getChildren().add(readyButton);
    }

    private void onReadyClicked() {
        if (selectedSlots.size() != MAX_SELECTION) {
            System.out.println("Bitte genau 3 Pokemon auswählen.");
            return;
        }

        buttonSound.play();
        String[] teamIds = getSelectedPokemonIds();

        // System.out.println("Ready geklickt, ausgewählt: ");
        // for (PokemonSlot slot : selectedSlots) {
        //     System.out.println(" - " + slot.id);
        // }

        MapSelectView mapSelect = new MapSelectView(client, teamIds);
        getScene().setRoot(mapSelect);
    }

    private void setupInfoBox() {
        Font pixelFont = Font.loadFont(
            "file:resources/fonts/pixel_text.ttf",
            14
        );

        Font pixelFontTitle = Font.loadFont(
            "file:resources/fonts/PressStart2P.ttf",
            14
        );
        infoBox = new Pane();
        infoBox.setVisible(false);

        Image panel = new Image(BASE + "character_select/pokemon_info_panel.png");
        infoPanel = new ImageView(panel);
        infoPanel.setFitWidth(300);
        infoPanel.setPreserveRatio(true);

        infoSprite = new ImageView();
        infoSprite.setFitWidth(65);
        infoSprite.setPreserveRatio(true);
        infoSprite.setLayoutX(43);
        infoSprite.setLayoutY(60);

        nameText = new Text();
        nameText.setFont(pixelFontTitle);
        nameText.setFill(Color.web("#4B2E83"));
        nameText.setLayoutX(180);
        nameText.setLayoutY(75);

        typeText = new Text();
        typeText.setFont(pixelFont);
        typeText.setFill(Color.web("#4B2E83"));
        typeText.setLayoutX(194);
        typeText.setLayoutY(113);

        hpText = new Text();
        hpText.setFont(pixelFont);
        hpText.setFill(Color.web("#4B2E83"));
        hpText.setLayoutX(238);
        hpText.setLayoutY(158);

        energyText = new Text();
        energyText.setFont(pixelFont);
        energyText.setFill(Color.web("#4B2E83"));
        energyText.setLayoutX(238);
        energyText.setLayoutY(182);

        speedText = new Text();
        speedText.setFont(pixelFont);
        speedText.setFill(Color.web("#4B2E83"));
        speedText.setLayoutX(238);
        speedText.setLayoutY(205);

        attack1Text = new Text();
        attack1Text.setFont(pixelFont);
        attack1Text.setFill(Color.web("#4B2E83"));
        attack1Text.setLayoutX(38);
        attack1Text.setLayoutY(278);

        attack2Text = new Text();
        attack2Text.setFont(pixelFont);
        attack2Text.setFill(Color.web("#4B2E83"));
        attack2Text.setLayoutX(165);
        attack2Text.setLayoutY(278);

        attack3Text = new Text();
        attack3Text.setFont(pixelFont);
        attack3Text.setFill(Color.web("#4B2E83"));
        attack3Text.setLayoutX(38);
        attack3Text.setLayoutY(330);

        attack4Text = new Text();
        attack4Text.setFont(pixelFont);
        attack4Text.setFill(Color.web("#4B2E83"));
        attack4Text.setLayoutX(165);
        attack4Text.setLayoutY(330);

        infoBox.getChildren().addAll(infoPanel, infoSprite, nameText, typeText, hpText, energyText, speedText, attack1Text, attack2Text, attack3Text, attack4Text);
        infoBox.setLayoutX(20);
        infoBox.setLayoutY(150);

        getChildren().add(infoBox);
    }

    private void showPokemonInfo(PokemonSlot slot) {
        Pokemon p = Pokedex.getPokemonById(slot.id);

        if (p == null) {
            return;
        }

        infoBox.setVisible(true);

        nameText.setText(p.getName());
        typeText.setText("" + p.getType());

        hpText.setText("" + p.getMaxHP());
        energyText.setText("" + p.getMaxEn());
        speedText.setText("" + p.getSpeed());

        Attack[] attacks = p.getAttacks();

        attack1Text.setText(attacks[0].getName());
        attack2Text.setText(attacks[1].getName());
        attack3Text.setText(attacks[2].getName());
        attack4Text.setText(attacks[3].getName());

        infoSprite.setImage(new Image(
            BASE + "pokemon/" + slot.type + "/" + slot.id + "/" + slot.id + "_pose1.png"
        ));
    }

    private String[] getSelectedPokemonIds() {
        String[] ids = new String[selectedSlots.size()];

        for (int i = 0; i < selectedSlots.size(); i++) {
            ids[i] = selectedSlots.get(i).id;
        }

        return ids;
    }

}
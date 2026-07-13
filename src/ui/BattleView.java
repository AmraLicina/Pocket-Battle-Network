package ui;

import java.nio.file.Paths;

import gamelogic.BattleState;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.util.Duration;

import model.Pokemon;
import model.Attack;
import model.Pokedex;

public class BattleView extends Pane {

    private final BattleController controller;

    // Hintergrund
    private ImageView background;

    // Pokémon
    private ImageView playerPokemon;
    private ImageView enemyPokemon;

    // Idle Animationen
    private Timeline playerIdleAnim;
    private Timeline enemyIdleAnim;
    private String currentPlayerType;
    private String currentPlayerId;
    private String currentEnemyType;
    private String currentEnemyId;

    // HP — originale Werte beibehalten
    private ImageView playerHpBar;
    private ImageView enemyHpBar;
    private Rectangle playerHpFill;
    private Rectangle playerEnergyFill;
    private Rectangle enemyHpFill;
    private Rectangle enemyEnergyFill;

    // HEALTH BAR EINSTELLUNGEN
    private static final double BAR_WIDTH = 250;   // Breite der Balken in Pixeln
    private static final double HP_HEIGHT = 10;    // Höhe des HP-Balkens
    private static final double EN_HEIGHT = 10;    // Höhe des Energie-Balkens

    // Position des SPIELER-Balkens (obere linke Ecke des Rahmens):
    private static final double PLAYER_BAR_X = 72;   // X-Position HP/Energy-Füllung
    private static final double PLAYER_HP_Y = 32;    // Y-Position HP-Füllung
    private static final double PLAYER_EN_Y = 92;    // Y-Position Energie-Füllung

    // Position des GEGNER-Balkens:
    private static final double ENEMY_BAR_X = 1280 - 72 - BAR_WIDTH; // X-Position
    private static final double ENEMY_HP_Y = 32;     // Y-Position HP-Füllung
    private static final double ENEMY_EN_Y = 92;     // Y-Position Energie-Füllung
   

    // Attackenmenü
    private ImageView attackMenu;
    private Pane attackButtons;

    // Nachrichtenkasten
    private ImageView messageBox;
    private Text messageText;

    // NACHRICHTEN-SCHRIFT EINSTELLUNGEN
    private static final double MESSAGE_FONT_SIZE = 16;  // Schriftgröße der Nachricht
    private static final double MESSAGE_X = 0.56;        // X-Position (relativ zur Breite)
    private static final double MESSAGE_Y = 0.81;        // Y-Position (relativ zur Höhe)


    // Texte
    private Text playerName;
    private Text enemyName;

    private Font pixelFont;

    public BattleView(String mapName, Pokemon player, Pokemon enemy, BattleController controller) {
        this.controller = controller;
        this.currentPlayerType = player.getType().toString().toLowerCase();
        this.currentPlayerId = player.getId();
        this.currentEnemyType = enemy.getType().toString().toLowerCase();
        this.currentEnemyId = enemy.getId();

        pixelFont = Font.loadFont(
            Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
            24
        );
        setupBackground(mapName);
        setupPokemon(player, enemy);
        setupHealthBars(player, enemy);
        setupAttackMenu(player);
        setupMessageBox();
        setMessage("Wähle eine Attacke aus!");
    }

    private Image loadImage(String path) {
        return new Image(Paths.get(path).toAbsolutePath().toUri().toString());
    }

    private void setupBackground(String mapName) {
        background = new ImageView(loadImage("resources/backgrounds/" + mapName + ".png"));
        background.setPreserveRatio(false);
        background.fitWidthProperty().bind(widthProperty());
        background.fitHeightProperty().bind(heightProperty());
        getChildren().add(background);
    }

    private void setupPokemon(Pokemon player, Pokemon enemy) {

        // --- Gegner ---
        Image enemyPose1 = loadImage("resources/pokemon/" + currentEnemyType + "/" + currentEnemyId + "/" + currentEnemyId + "_pose1.png");
        Image enemyPose2 = loadImage("resources/pokemon/" + currentEnemyType + "/" + currentEnemyId + "/" + currentEnemyId + "_pose2.png");

        enemyPokemon = new ImageView(enemyPose1);
        enemyPokemon.setPreserveRatio(true);
        enemyPokemon.setScaleX(-1);
        enemyPokemon.fitWidthProperty().bind(widthProperty().multiply(0.12));
        enemyPokemon.xProperty().bind(widthProperty().multiply(0.65));
        enemyPokemon.yProperty().bind(heightProperty().multiply(0.40));

        enemyIdleAnim = new Timeline(
            new KeyFrame(Duration.millis(400), e -> enemyPokemon.setImage(enemyPose1)),
            new KeyFrame(Duration.millis(800), e -> enemyPokemon.setImage(enemyPose2))
        );
        enemyIdleAnim.setCycleCount(Timeline.INDEFINITE);
        enemyIdleAnim.play();

        // --- Spieler ---
        Image playerPose1 = loadImage("resources/pokemon/" + currentPlayerType + "/" + currentPlayerId + "/" + currentPlayerId + "_pose1.png");
        Image playerPose2 = loadImage("resources/pokemon/" + currentPlayerType + "/" + currentPlayerId + "/" + currentPlayerId + "_pose2.png");

        playerPokemon = new ImageView(playerPose1);
        playerPokemon.setPreserveRatio(true);
        playerPokemon.fitWidthProperty().bind(widthProperty().multiply(0.14));
        playerPokemon.xProperty().bind(widthProperty().multiply(0.21));
        playerPokemon.yProperty().bind(heightProperty().multiply(0.37));

        playerIdleAnim = new Timeline(
            new KeyFrame(Duration.millis(400), e -> playerPokemon.setImage(playerPose1)),
            new KeyFrame(Duration.millis(800), e -> playerPokemon.setImage(playerPose2))
        );
        playerIdleAnim.setCycleCount(Timeline.INDEFINITE);
        playerIdleAnim.play();

        // --- Namen ---
        playerName = new Text(player.getName());
        playerName.setFill(Color.WHITE);
        playerName.setFont(Font.font(24));
        playerName.xProperty().bind(widthProperty().multiply(0.09));
        playerName.yProperty().bind(heightProperty().multiply(0.08));

        enemyName = new Text(enemy.getName());
        enemyName.setFill(Color.WHITE);
        enemyName.setFont(Font.font(24));
        enemyName.xProperty().bind(widthProperty().multiply(0.79));
        enemyName.yProperty().bind(heightProperty().multiply(0.08));

        getChildren().addAll(enemyPokemon, playerPokemon, enemyName, playerName);
    }

    // Spieler-Angriffsbewegung: nach rechts (Richtung Gegner)
    public void playPlayerAttackAnimation(Runnable onFinished) {
        if (playerIdleAnim != null) playerIdleAnim.stop();

        TranslateTransition moveForward = new TranslateTransition(Duration.millis(150), playerPokemon);
        moveForward.setByX(widthProperty().get() * 0.08);

        TranslateTransition moveBack = new TranslateTransition(Duration.millis(150), playerPokemon);
        moveBack.setByX(-widthProperty().get() * 0.08);

        moveForward.setOnFinished(e -> moveBack.play());
        moveBack.setOnFinished(e -> {
            if (playerIdleAnim != null) playerIdleAnim.play();
            if (onFinished != null) onFinished.run();
        });

        moveForward.play();
    }

    // Gegner-Angriffsbewegung: nach links (Richtung Spieler)
    public void playEnemyAttackAnimation(Runnable onFinished) {
        if (enemyIdleAnim != null) enemyIdleAnim.stop();

        TranslateTransition moveForward = new TranslateTransition(Duration.millis(150), enemyPokemon);
        moveForward.setByX(-widthProperty().get() * 0.08); // nach links

        TranslateTransition moveBack = new TranslateTransition(Duration.millis(150), enemyPokemon);
        moveBack.setByX(widthProperty().get() * 0.08); // zurück nach rechts

        moveForward.setOnFinished(e -> moveBack.play());
        moveBack.setOnFinished(e -> {
            if (enemyIdleAnim != null) enemyIdleAnim.play();
            if (onFinished != null) onFinished.run();
        });

        moveForward.play();
    }

    private void setupHealthBars(Pokemon player, Pokemon enemy) {

        playerHpFill = new Rectangle(BAR_WIDTH, HP_HEIGHT);
        playerHpFill.setFill(Color.RED);
        playerHpFill.setLayoutX(PLAYER_BAR_X);
        playerHpFill.setLayoutY(PLAYER_HP_Y);

        playerEnergyFill = new Rectangle(BAR_WIDTH, EN_HEIGHT);
        playerEnergyFill.setFill(Color.YELLOW);
        playerEnergyFill.setLayoutX(PLAYER_BAR_X);
        playerEnergyFill.setLayoutY(PLAYER_EN_Y);

        enemyHpFill = new Rectangle(BAR_WIDTH, HP_HEIGHT);
        enemyHpFill.setFill(Color.RED);
        enemyHpFill.setLayoutX(ENEMY_BAR_X);
        enemyHpFill.setLayoutY(ENEMY_HP_Y);

        enemyEnergyFill = new Rectangle(BAR_WIDTH, EN_HEIGHT);
        enemyEnergyFill.setFill(Color.YELLOW);
        enemyEnergyFill.setLayoutX(ENEMY_BAR_X);
        enemyEnergyFill.setLayoutY(ENEMY_EN_Y);

        playerHpBar = new ImageView(loadImage("resources/battle_ui/health_bar.png"));
        playerHpBar.setPreserveRatio(true);
        playerHpBar.fitWidthProperty().bind(widthProperty().multiply(0.28));
        playerHpBar.setLayoutX(0);
        playerHpBar.setLayoutY(0);

        enemyHpBar = new ImageView(loadImage("resources/battle_ui/health_bar.png"));
        enemyHpBar.setScaleX(-1);
        enemyHpBar.setPreserveRatio(true);
        enemyHpBar.fitWidthProperty().bind(widthProperty().multiply(0.28));
        enemyHpBar.layoutXProperty().bind(
            widthProperty().subtract(enemyHpBar.fitWidthProperty()).subtract(0)
        );
        enemyHpBar.setLayoutY(0);

        getChildren().addAll(
            playerHpBar, enemyHpBar,
            playerHpFill, playerEnergyFill,
            enemyHpFill, enemyEnergyFill
        );

        playerHpFill.toFront();
        playerEnergyFill.toFront();
        enemyHpFill.toFront();
        enemyEnergyFill.toFront();

        updateBars(player, enemy);
    }

    private void updateBars(Pokemon player, Pokemon enemy) {
        playerHpFill.setWidth(BAR_WIDTH * ((double) player.getHp() / player.getMaxHP()));
        playerEnergyFill.setWidth(BAR_WIDTH * ((double) player.getCurrEn() / player.getMaxEn()));
        enemyHpFill.setWidth(BAR_WIDTH * ((double) enemy.getHp() / enemy.getMaxHP()));
        enemyEnergyFill.setWidth(BAR_WIDTH * ((double) enemy.getCurrEn() / enemy.getMaxEn()));
    }

    private void setupAttackMenu(Pokemon player) {
        attackMenu = new ImageView(loadImage("resources/battle_ui/attack_screen.png"));
        attackMenu.setPreserveRatio(false);
        attackMenu.fitWidthProperty().bind(widthProperty().multiply(0.50));
        attackMenu.fitHeightProperty().bind(heightProperty().multiply(0.28));
        attackMenu.xProperty().bind(widthProperty().multiply(0.00));
        attackMenu.yProperty().bind(heightProperty().multiply(0.72));

        getChildren().add(attackMenu);

        Attack[] attacks = player.getAttacks();
        attackButtons = new Pane();
        attackButtons.getChildren().addAll(
            createAttackButton(attacks[0], 0, 0.01, 0.77),
            createAttackButton(attacks[1], 1, 0.25, 0.77),
            createAttackButton(attacks[2], 2, 0.01, 0.89),
            createAttackButton(attacks[3], 3, 0.25, 0.89)
        );

        getChildren().add(attackButtons);
    }

    private void setupMessageBox() {
        messageBox = new ImageView(loadImage("resources/battle_ui/battle_info_box.png"));
        messageBox.setPreserveRatio(false);
        messageBox.fitWidthProperty().bind(widthProperty().multiply(0.48));
        messageBox.fitHeightProperty().bind(heightProperty().multiply(0.28));
        messageBox.xProperty().bind(widthProperty().multiply(0.52));
        messageBox.yProperty().bind(heightProperty().multiply(0.72));

        messageText = new Text();
        messageText.setFill(Color.rgb(50, 50, 50));
 
        messageText.setFont(Font.loadFont(
            Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
            MESSAGE_FONT_SIZE
        ));
        messageText.xProperty().bind(widthProperty().multiply(MESSAGE_X));
        messageText.yProperty().bind(heightProperty().multiply(MESSAGE_Y));

        getChildren().addAll(messageBox, messageText);
    }

    public void setMessage(String message) {
        if (messageText != null) {
            messageText.setText(message);
        }
    }

    private Pane createAttackButton(Attack attack, int slot, double x, double y) {
        Pane button = new Pane();

        Image normalImg = loadImage("resources/battle_ui/attack_button.png");
        Image pressedImg = loadImage("resources/battle_ui/attack_button_pressed.png");

        ImageView bg = new ImageView(normalImg);
        bg.setPreserveRatio(false);
        bg.fitWidthProperty().bind(widthProperty().multiply(0.2));
        bg.fitHeightProperty().bind(heightProperty().multiply(0.099));

        button.prefWidthProperty().bind(bg.fitWidthProperty());
        button.prefHeightProperty().bind(bg.fitHeightProperty());

        // ATTACKEN-SCHRIFT EINSTELLUNGEN maybe noch ändern
        Text text = new Text(attack.getName());
        text.setFill(Color.rgb(66, 36, 69));
        text.setFont(pixelFont);
        text.setLayoutX(37);     // ← X-Abstand vom linken Rand des Buttons
        text.layoutYProperty().bind(bg.fitHeightProperty().divide(2).add(6)); // ← Y-Position (vertikal zentriert + 6px)

        Text info = new Text(attack.getDamage() + "/" + attack.getCost());
        info.setFill(Color.rgb(66, 36, 69));
        info.setFont(Font.font(pixelFont.getFamily(), 14)); // ← Schriftgröße für Schaden/Kosten (hier: 14)
        info.layoutXProperty().bind(bg.fitWidthProperty().subtract(65)); // ← 65px vom rechten Rand
        info.layoutYProperty().bind(bg.fitHeightProperty().divide(2).add(6));

        button.layoutXProperty().bind(widthProperty().multiply(x));
        button.layoutYProperty().bind(heightProperty().multiply(y));

        button.getChildren().addAll(bg, text, info);

        button.setOnMousePressed(e -> bg.setImage(pressedImg));

        button.setOnMouseReleased(e -> {
            bg.setImage(normalImg);
            playPlayerAttackAnimation(null);
            setMessage(attack.getName() + "!");
            controller.selectAttack(slot);
        });

        return button;
    }

    public void updateBattleState(BattleState state) {
        if (state == null || state.playerMon == null || state.targetMon == null) {
            return;
        }

        playerName.setText(state.playerMon.name);
        enemyName.setText(state.targetMon.name);

        if (!state.playerMon.id.equals(currentPlayerId)) {
            currentPlayerId = state.playerMon.id;
            currentPlayerType = state.playerMon.type.toLowerCase();
            updatePlayerIdleAnim();
        }

        if (!state.targetMon.id.equals(currentEnemyId)) {
            currentEnemyId = state.targetMon.id;
            currentEnemyType = state.targetMon.type.toLowerCase();
            updateEnemyIdleAnim();
        }

        updateAttackMenu(state.playerMon.id);

        playerPokemon.setImage(loadImage(
            "resources/pokemon/" + state.playerMon.type.toLowerCase() + "/" +
            state.playerMon.id + "/" + state.playerMon.id + "_pose1.png"
        ));

        enemyPokemon.setImage(loadImage(
            "resources/pokemon/" + state.targetMon.type.toLowerCase() + "/" +
            state.targetMon.id + "/" + state.targetMon.id + "_pose1.png"
        ));

        double playerHpPercent = state.playerMon.maxHp > 0
            ? (double) state.playerMon.hp / state.playerMon.maxHp : 0;
        double playerEnergyPercent = state.playerMon.maxEnergy > 0
            ? (double) state.playerMon.energy / state.playerMon.maxEnergy : 0;
        double enemyHpPercent = state.targetMon.maxHp > 0
            ? (double) state.targetMon.hp / state.targetMon.maxHp : 0;
        double enemyEnergyPercent = state.targetMon.maxEnergy > 0
            ? (double) state.targetMon.energy / state.targetMon.maxEnergy : 0;

        playerHpFill.setWidth(BAR_WIDTH * playerHpPercent);
        playerEnergyFill.setWidth(BAR_WIDTH * playerEnergyPercent);
        enemyHpFill.setWidth(BAR_WIDTH * enemyHpPercent);
        enemyEnergyFill.setWidth(BAR_WIDTH * enemyEnergyPercent);

        // Gegner-Angriff simulieren wenn neuer State ankommt
        playEnemyAttackAnimation(null);

        if (state.playerMon.hp <= 0) {
            setMessage(state.playerMon.name + " is defeated!");
        } else if (state.targetMon.hp <= 0) {
            setMessage(state.targetMon.name + " is defeated!");
        } else {
            setMessage("Choose your Attack!");
        }
    }

    private void updatePlayerIdleAnim() {
        if (playerIdleAnim != null) playerIdleAnim.stop();

        Image pose1 = loadImage("resources/pokemon/" + currentPlayerType + "/" + currentPlayerId + "/" + currentPlayerId + "_pose1.png");
        Image pose2 = loadImage("resources/pokemon/" + currentPlayerType + "/" + currentPlayerId + "/" + currentPlayerId + "_pose2.png");

        playerPokemon.setImage(pose1);

        playerIdleAnim = new Timeline(
            new KeyFrame(Duration.millis(400), e -> playerPokemon.setImage(pose1)),
            new KeyFrame(Duration.millis(800), e -> playerPokemon.setImage(pose2))
        );
        playerIdleAnim.setCycleCount(Timeline.INDEFINITE);
        playerIdleAnim.play();
    }

    private void updateEnemyIdleAnim() {
        if (enemyIdleAnim != null) enemyIdleAnim.stop();

        Image pose1 = loadImage("resources/pokemon/" + currentEnemyType + "/" + currentEnemyId + "/" + currentEnemyId + "_pose1.png");
        Image pose2 = loadImage("resources/pokemon/" + currentEnemyType + "/" + currentEnemyId + "/" + currentEnemyId + "_pose2.png");

        enemyPokemon.setImage(pose1);

        enemyIdleAnim = new Timeline(
            new KeyFrame(Duration.millis(400), e -> enemyPokemon.setImage(pose1)),
            new KeyFrame(Duration.millis(800), e -> enemyPokemon.setImage(pose2))
        );
        enemyIdleAnim.setCycleCount(Timeline.INDEFINITE);
        enemyIdleAnim.play();
    }

    private void updateAttackMenu(String pokemonId) {
        Pokemon pokemon = Pokedex.getPokemonById(pokemonId);
        attackButtons.getChildren().clear();
        Attack[] attacks = pokemon.getAttacks();
        attackButtons.getChildren().addAll(
            createAttackButton(attacks[0], 0, 0.01, 0.77),
            createAttackButton(attacks[1], 1, 0.25, 0.77),
            createAttackButton(attacks[2], 2, 0.01, 0.89),
            createAttackButton(attacks[3], 3, 0.25, 0.89)
        );
    }
}
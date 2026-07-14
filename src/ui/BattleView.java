package ui;

import java.nio.file.Paths;

import gamelogic.BattleState;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.ScaleTransition;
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

    private ImageView background;

    private ImageView playerPokemon;
    private ImageView enemyPokemon;

    private Timeline playerIdleAnim;
    private Timeline enemyIdleAnim;
    private String currentPlayerType;
    private String currentPlayerId;
    private String currentEnemyType;
    private String currentEnemyId;

    private ImageView playerHpBar;
    private ImageView enemyHpBar;
    private Rectangle playerHpFill;
    private Rectangle playerEnergyFill;
    private Rectangle enemyHpFill;
    private Rectangle enemyEnergyFill;

    private double playerHpPercent = 1.0;
    private double playerEnPercent = 1.0;
    private double enemyHpPercent = 1.0;
    private double enemyEnPercent = 1.0;

    private boolean battleOver = false;
    private boolean isFaintAnimating = false;

    private static final double BAR_IMG_W = 77.0;
    private static final double BAR_IMG_H = 33.0;
    private static final double BAR_START_X = 16.0;
    private static final double BAR_FILL_W = 53.0;
    private static final double BAR_HP_Y = 7.0;
    private static final double BAR_HP_H = 2.0;
    private static final double BAR_EN_Y = 19.2;
    private static final double BAR_EN_H = 2.0;

    private ImageView attackMenu;
    private Pane attackButtons;

    private ImageView messageBox;
    private Text messageText;

    private Text playerName;
    private Text enemyName;

    private Font pixelFont;

    private javafx.scene.media.AudioClip attackSound;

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

        MusicManager.play("resources/sounds/battle_music.wav");

        attackSound = new javafx.scene.media.AudioClip(
            new java.io.File("resources/sounds/attack_sound.mp3").toURI().toString()
        );

        setupBackground(mapName);
        setupPokemon(player, enemy);
        setupHealthBars(player, enemy);
        setupAttackMenu(player);
        setupMessageBox();
        setMessage("Choose your attack!");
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

    public void playEnemyAttackAnimation(Runnable onFinished) {
        if (enemyIdleAnim != null) enemyIdleAnim.stop();

        TranslateTransition moveForward = new TranslateTransition(Duration.millis(150), enemyPokemon);
        moveForward.setByX(-widthProperty().get() * 0.08);

        TranslateTransition moveBack = new TranslateTransition(Duration.millis(150), enemyPokemon);
        moveBack.setByX(widthProperty().get() * 0.08);

        moveForward.setOnFinished(e -> moveBack.play());
        moveBack.setOnFinished(e -> {
            if (enemyIdleAnim != null) enemyIdleAnim.play();
            if (onFinished != null) onFinished.run();
        });

        moveForward.play();
    }

    private void playFaintAnimation(ImageView pokemonSprite, Runnable onFinished) {
        if (pokemonSprite == enemyPokemon && enemyIdleAnim != null) {
            enemyIdleAnim.stop();
        }
        if (pokemonSprite == playerPokemon && playerIdleAnim != null) {
            playerIdleAnim.stop();
        }

        TranslateTransition sink = new TranslateTransition(Duration.millis(600), pokemonSprite);
        sink.setByY(150);
        sink.setInterpolator(Interpolator.EASE_IN);
        sink.setOnFinished(e -> {
            pokemonSprite.setVisible(false);
            pokemonSprite.setTranslateY(0);
            if (onFinished != null) {
                onFinished.run();
            }
        });
        sink.play();
    }

    private void setupHealthBars(Pokemon player, Pokemon enemy) {

        playerHpBar = new ImageView(loadImage("resources/battle_ui/health_bar.png"));
        playerHpBar.setPreserveRatio(true);
        playerHpBar.fitWidthProperty().bind(widthProperty().multiply(0.28));
        playerHpBar.setLayoutX(0);
        playerHpBar.setLayoutY(0);

        enemyHpBar = new ImageView(loadImage("resources/battle_ui/health_bar.png"));
        enemyHpBar.setScaleX(-1);
        enemyHpBar.setPreserveRatio(true);
        enemyHpBar.fitWidthProperty().bind(widthProperty().multiply(0.28));
        enemyHpBar.layoutXProperty().bind(widthProperty().subtract(enemyHpBar.fitWidthProperty()));
        enemyHpBar.setLayoutY(0);

        playerHpFill = new Rectangle();
        playerHpFill.setFill(Color.web("#CD4D6A"));

        playerEnergyFill = new Rectangle();
        playerEnergyFill.setFill(Color.web("#c8b430"));

        enemyHpFill = new Rectangle();
        enemyHpFill.setFill(Color.web("#CD4D6A"));

        enemyEnergyFill = new Rectangle();
        enemyEnergyFill.setFill(Color.web("#c8b430"));

        getChildren().addAll(playerHpBar, enemyHpBar,
            playerHpFill, playerEnergyFill,
            enemyHpFill, enemyEnergyFill);

        playerHpFill.toFront();
        playerEnergyFill.toFront();
        enemyHpFill.toFront();
        enemyEnergyFill.toFront();

        playerHpPercent = (double) player.getHp() / player.getMaxHP();
        playerEnPercent = (double) player.getCurrEn() / player.getMaxEn();
        enemyHpPercent = (double) enemy.getHp() / enemy.getMaxHP();
        enemyEnPercent = (double) enemy.getCurrEn() / enemy.getMaxEn();

        playerHpBar.boundsInParentProperty().addListener((obs, oldB, newB) -> updateBarFromBounds());
        enemyHpBar.boundsInParentProperty().addListener((obs, oldB, newB) -> updateBarFromBounds());
    }

    private void updateBarFromBounds() {
        if (playerHpBar == null || enemyHpBar == null) return;

        double barW = playerHpBar.getBoundsInParent().getWidth();
        double barH = playerHpBar.getBoundsInParent().getHeight();
        double barX = playerHpBar.getBoundsInParent().getMinX();
        double barY = playerHpBar.getBoundsInParent().getMinY();

        double scaleX = barW / BAR_IMG_W;
        double scaleY = barH / BAR_IMG_H;

        double fillX = barX + BAR_START_X * scaleX;
        double fillW = BAR_FILL_W * scaleX;
        double hpH = BAR_HP_H * scaleY;
        double enH = BAR_EN_H * scaleY;
        double hpY = barY + BAR_HP_Y * scaleY;
        double enY = barY + BAR_EN_Y * scaleY;

        playerHpFill.setLayoutX(fillX);
        playerHpFill.setLayoutY(hpY);
        playerHpFill.setWidth(fillW * playerHpPercent);
        playerHpFill.setHeight(hpH);

        playerEnergyFill.setLayoutX(fillX);
        playerEnergyFill.setLayoutY(enY);
        playerEnergyFill.setWidth(fillW * playerEnPercent);
        playerEnergyFill.setHeight(enH);

        double enemyBarW = enemyHpBar.getBoundsInParent().getWidth();
        double enemyBarH = enemyHpBar.getBoundsInParent().getHeight();
        double enemyBarX = enemyHpBar.getBoundsInParent().getMinX();
        double enemyBarY = enemyHpBar.getBoundsInParent().getMinY();

        double eScaleX = enemyBarW / BAR_IMG_W;
        double eScaleY = enemyBarH / BAR_IMG_H;

        double enemyFillW = BAR_FILL_W * eScaleX;
        double enemyFillX = enemyBarX + enemyBarW - BAR_START_X * eScaleX - enemyFillW;
        double enemyHpY = enemyBarY + BAR_HP_Y * eScaleY;
        double enemyEnY = enemyBarY + BAR_EN_Y * eScaleY;

        enemyHpFill.setLayoutX(enemyFillX + enemyFillW * (1 - enemyHpPercent));
        enemyHpFill.setLayoutY(enemyHpY);
        enemyHpFill.setWidth(enemyFillW * enemyHpPercent);
        enemyHpFill.setHeight(BAR_HP_H * eScaleY);

        enemyEnergyFill.setLayoutX(enemyFillX + enemyFillW * (1 - enemyEnPercent));
        enemyEnergyFill.setLayoutY(enemyEnY);
        enemyEnergyFill.setWidth(enemyFillW * enemyEnPercent);
        enemyEnergyFill.setHeight(BAR_EN_H * eScaleY);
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
            22
        ));
        messageText.xProperty().bind(widthProperty().multiply(0.56));
        messageText.yProperty().bind(heightProperty().multiply(0.81));

        widthProperty().addListener((obs, oldW, newW) ->
            messageText.setFont(Font.loadFont(
                Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
                newW.doubleValue() * (22.0 / 1280.0)
            ))
        );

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

        Text text = new Text(attack.getName());
        text.setFill(Color.rgb(66, 36, 69));
        text.setFont(Font.loadFont(
            Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
            getWidth() * 0.016
        ));
        text.setLayoutX(60);
        text.layoutYProperty().bind(bg.fitHeightProperty().divide(2).add(6));

        widthProperty().addListener((obs, oldW, newW) ->
            text.setFont(Font.loadFont(
                Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
                newW.doubleValue() * 0.016
            ))
        );

        Text info = new Text(attack.getDamage() + "/" + attack.getCost());
        info.setFill(Color.rgb(66, 36, 69));
        info.setFont(Font.loadFont(
            Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
            getWidth() * 0.011
        ));
        info.layoutXProperty().bind(bg.fitWidthProperty().multiply(0.75));
        info.layoutYProperty().bind(bg.fitHeightProperty().divide(2).add(6));

        widthProperty().addListener((obs, oldW, newW) ->
            info.setFont(Font.loadFont(
                Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
                newW.doubleValue() * 0.011
            ))
        );

        button.layoutXProperty().bind(widthProperty().multiply(x));
        button.layoutYProperty().bind(heightProperty().multiply(y));

        button.getChildren().addAll(bg, text, info);

        button.setOnMousePressed(e -> bg.setImage(pressedImg));

        button.setOnMouseReleased(e -> {
            if (battleOver) return;
            bg.setImage(normalImg);
            playPlayerAttackAnimation(null);
            setMessage(attack.getName() + "!");
            if (attackSound != null) attackSound.play();
            controller.selectAttack(slot);
        });

        return button;
    }

    public void updateBattleState(BattleState state) {
        if (state == null || state.playerMon == null || state.targetMon == null) {
            return;
        }

        if (battleOver || isFaintAnimating) return;

        if (!state.playerMon.id.equals(currentPlayerId)) {
            isFaintAnimating = true;
            playFaintAnimation(playerPokemon, () -> {
                isFaintAnimating = false;
                currentPlayerId = state.playerMon.id;
                currentPlayerType = state.playerMon.type.toLowerCase();
                playerName.setText(state.playerMon.name);
                updatePlayerIdleAnim();
                playerPokemon.setVisible(true);
                playerHpPercent = state.playerMon.maxHp > 0
                    ? (double) state.playerMon.hp / state.playerMon.maxHp : 0;
                playerEnPercent = state.playerMon.maxEnergy > 0
                    ? (double) state.playerMon.energy / state.playerMon.maxEnergy : 0;
                updateBarFromBounds();
                updateAttackMenu(state.playerMon.id);
                updateBattleState(state);
            });
            return;
        }

        if (!state.targetMon.id.equals(currentEnemyId)) {
            isFaintAnimating = true;
            playFaintAnimation(enemyPokemon, () -> {
                isFaintAnimating = false;
                currentEnemyId = state.targetMon.id;
                currentEnemyType = state.targetMon.type.toLowerCase();
                enemyName.setText(state.targetMon.name);
                updateEnemyIdleAnim();
                enemyPokemon.setVisible(true);
                enemyHpPercent = state.targetMon.maxHp > 0
                    ? (double) state.targetMon.hp / state.targetMon.maxHp : 0;
                enemyEnPercent = state.targetMon.maxEnergy > 0
                    ? (double) state.targetMon.energy / state.targetMon.maxEnergy : 0;
                updateBarFromBounds();
                updateBattleState(state);
            });
            return;
        }

        playerName.setText(state.playerMon.name);
        enemyName.setText(state.targetMon.name);

        updateAttackMenu(state.playerMon.id);

        playerHpPercent = state.playerMon.maxHp > 0
            ? (double) state.playerMon.hp / state.playerMon.maxHp : 0;
        playerEnPercent = state.playerMon.maxEnergy > 0
            ? (double) state.playerMon.energy / state.playerMon.maxEnergy : 0;
        enemyHpPercent = state.targetMon.maxHp > 0
            ? (double) state.targetMon.hp / state.targetMon.maxHp : 0;
        enemyEnPercent = state.targetMon.maxEnergy > 0
            ? (double) state.targetMon.energy / state.targetMon.maxEnergy : 0;

        updateBarFromBounds();

        playEnemyAttackAnimation(null);
        enemyPokemon.setVisible(true);
        enemyName.setVisible(true);

        if (state.playerMon.hp <= 0) {
            isFaintAnimating = true;
            playFaintAnimation(playerPokemon, () -> {
                isFaintAnimating = false;
                setMessage(state.playerMon.name + " is defeated!");
                showEndGameScreen(false);
            });
        } else if (state.targetMon.hp <= 0) {
            isFaintAnimating = true;
            playFaintAnimation(enemyPokemon, () -> {
                isFaintAnimating = false;
                setMessage(state.targetMon.name + " is defeated!");
                showEndGameScreen(true);
            });
        } else {
            setMessage("Choose your attack!");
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

    public void hideEnemyUntilState() {
        enemyPokemon.setVisible(false);
        enemyName.setVisible(false);
    }

    public boolean isBattleOver() {
        return battleOver;
    }

    private void showEndGameScreen(boolean won) {
        battleOver = true;
        String fileName = won ? "victory_text.png" : "game_over_text.png";
        Image endImage = loadImage("resources/battle_ui/" + fileName);
        ImageView endView = new ImageView(endImage);

        endView.setPreserveRatio(true);
        endView.fitWidthProperty().bind(widthProperty().multiply(0.4));

        endView.layoutXProperty().bind(
            widthProperty().divide(2).subtract(endView.fitWidthProperty().divide(2))
        );
        double aspectRatio = endImage.getHeight() / endImage.getWidth();
        endView.layoutYProperty().bind(
            heightProperty().divide(2).subtract(endView.fitWidthProperty().multiply(aspectRatio).divide(2))
        );

        getChildren().add(endView);
        endView.toFront();

        ScaleTransition popUp = new ScaleTransition(Duration.millis(800), endView);
        popUp.setFromX(0);
        popUp.setFromY(0);
        popUp.setToX(1);
        popUp.setToY(1);
        popUp.setInterpolator(Interpolator.SPLINE(0.1, 1.0, 0.3, 1.2));

        if (won) {
            MusicManager.play("resources/sounds/victory_sound.mp3");
        }

        popUp.play();
    }
}
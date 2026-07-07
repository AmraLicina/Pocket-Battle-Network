package ui;

import java.nio.file.Paths;

import javafx.geometry.NodeOrientation;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

import model.Pokemon;
import model.Attack;


//Kampfansicht
public class BattleView extends Pane {

    private static final String BASE = "file:resources/";

    // Hintergrund
    private ImageView background;

    // Pokémon
    private ImageView playerPokemon;
    private ImageView enemyPokemon;

    // HP
    private ImageView playerHpBar;
    private ImageView enemyHpBar;
    private Rectangle playerHpFill;
    private Rectangle playerEnergyFill;
    private Rectangle enemyHpFill;
    private Rectangle enemyEnergyFill;
    private static final double BAR_WIDTH = 250;
    private static final double HP_HEIGHT = 10;
    private static final double EN_HEIGHT = 10;

    // Attackenmenü
    private ImageView attackMenu;

    // Buttons
    private ImageView attackButton1;
    private ImageView attackButton2;
    private ImageView attackButton3;
    private ImageView attackButton4;

    // Texte
    private Text playerName;
    private Text enemyName;
    // private Text attackText;

    private Text attack1Text;
    private Text attack2Text;
    private Text attack3Text;
    private Text attack4Text;

    private Font pixelFont;

    

    public BattleView(String mapName, Pokemon player, Pokemon enemy) {
        pixelFont = Font.loadFont(
            Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
            18
        );
        setupBackground(mapName);
        setupPokemon(player, enemy);
        setupHealthBars(player, enemy);
        setupAttackMenu(player);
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
        enemyPokemon = new ImageView(loadImage(
            "resources/pokemon/" + enemy.getType().toString().toLowerCase() + "/" +
            enemy.getId() + "/" + enemy.getId() + "_pose1.png"
        ));
        enemyPokemon.setPreserveRatio(true);
        enemyPokemon.setScaleX(-1);
        enemyPokemon.fitWidthProperty().bind(widthProperty().multiply(0.12));
        enemyPokemon.xProperty().bind(widthProperty().multiply(0.65));
        enemyPokemon.yProperty().bind(heightProperty().multiply(0.40));

        playerPokemon = new ImageView(loadImage(
            "resources/pokemon/" + player.getType().toString().toLowerCase() + "/" +
            player.getId() + "/" + player.getId() + "_pose1.png"
        ));
        playerPokemon.setPreserveRatio(true);
        playerPokemon.fitWidthProperty().bind(widthProperty().multiply(0.14));
        playerPokemon.xProperty().bind(widthProperty().multiply(0.21));
        playerPokemon.yProperty().bind(heightProperty().multiply(0.37));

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

    private void setupHealthBars(Pokemon player, Pokemon enemy) {

        // Spieler HP 
        playerHpFill = new Rectangle(BAR_WIDTH, HP_HEIGHT);
        playerHpFill.setFill(Color.RED);
        playerHpFill.setLayoutX(72);
        playerHpFill.setLayoutY(32);

        playerEnergyFill = new Rectangle(BAR_WIDTH, EN_HEIGHT);
        playerEnergyFill.setFill(Color.YELLOW);
        playerEnergyFill.setLayoutX(72);
        playerEnergyFill.setLayoutY(92);

        // Gegner HP
        enemyHpFill = new Rectangle(BAR_WIDTH, HP_HEIGHT);
        enemyHpFill.setFill(Color.RED);
        enemyHpFill.setLayoutX(1280 - 72 - BAR_WIDTH);
        enemyHpFill.setLayoutY(32);

        enemyEnergyFill = new Rectangle(BAR_WIDTH, EN_HEIGHT);
        enemyEnergyFill.setFill(Color.YELLOW);
        enemyEnergyFill.setLayoutX(1280 - 72 - BAR_WIDTH);
        enemyEnergyFill.setLayoutY(92);

        // Rahmen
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
            widthProperty()
                .subtract(enemyHpBar.fitWidthProperty())
                .subtract(0)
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

        attackMenu.fitWidthProperty().bind(widthProperty().multiply(0.52));
        attackMenu.fitHeightProperty().bind(heightProperty().multiply(0.28));

        attackMenu.xProperty().bind(widthProperty().multiply(0.00));
        attackMenu.yProperty().bind(heightProperty().multiply(0.72));

        getChildren().add(attackMenu);

        Attack[] attacks = player.getAttacks();

        getChildren().addAll(
            createAttackButton(attacks[0], 0.13, 0.815),
            createAttackButton(attacks[1], 0.37, 0.815),
            createAttackButton(attacks[2], 0.13, 0.935),
            createAttackButton(attacks[3], 0.37, 0.935)
        );
    }

    private Pane createAttackButton(Attack attack, double x, double y) {
        Pane button = new Pane();

        Image normalImg = loadImage("resources/battle_ui/attack_button.png");
        Image pressedImg = loadImage("resources/battle_ui/attack_button_pressed.png");

        ImageView bg = new ImageView(normalImg);
        bg.setPreserveRatio(false);
        bg.fitWidthProperty().bind(widthProperty().multiply(0.19));
        bg.fitHeightProperty().bind(heightProperty().multiply(0.075));

        Text text = new Text(attack.getName());
        text.setFill(Color.DARKMAGENTA);
        text.setFont(pixelFont); 

        text.layoutXProperty().bind(
        button.prefWidthProperty().divide(2)
            .subtract(text.layoutBoundsProperty().get().getWidth() / 2)
        );

        text.layoutYProperty().bind(
            button.prefHeightProperty().divide(2).add(6)
        );

        button.layoutXProperty().bind(widthProperty().multiply(x));
        button.layoutYProperty().bind(heightProperty().multiply(y));

        button.getChildren().add(text);

        button.setOnMousePressed(e -> {
            button.setOpacity(0.65);
            text.setTranslateY(2);
        });

        button.setOnMouseReleased(e -> {
            button.setOpacity(1.0);
            text.setTranslateY(0);
            System.out.println("Attack: " + attack.getName());
        });

        return button;
    }

    private Text createAttackText(String text, double x, double y) {
        Text attackText = new Text(text);
        attackText.setFill(Color.WHITE);
        attackText.setFont(pixelFont);
        attackText.xProperty().bind(widthProperty().multiply(x));
        attackText.yProperty().bind(heightProperty().multiply(y));
        return attackText;
    }


}
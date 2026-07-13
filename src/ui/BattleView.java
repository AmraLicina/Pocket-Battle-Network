package ui;

import java.nio.file.Paths;

import gamelogic.BattleState;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

import model.Pokemon;
import model.Attack;
import model.Pokedex;


//Kampfansicht
public class BattleView extends Pane {

    // private static final String BASE = "file:resources/";
    private final BattleController controller;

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
    private Pane attackButtons;

    // Texte
    private Text playerName;
    private Text enemyName;
    // private Text attackText;

    private Font pixelFont;

    

    public BattleView(String mapName, Pokemon player, Pokemon enemy, BattleController controller) {
        this.controller = controller;
        pixelFont = Font.loadFont(
            Paths.get("resources/fonts/pixel_text.ttf").toAbsolutePath().toUri().toString(),
            24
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

        attackMenu.fitWidthProperty().bind(widthProperty().multiply(0.50));
        attackMenu.fitHeightProperty().bind(heightProperty().multiply(0.28));

        attackMenu.xProperty().bind(widthProperty().multiply(0.00));
        attackMenu.yProperty().bind(heightProperty().multiply(0.72));

        getChildren().add(attackMenu);

        Attack[] attacks = player.getAttacks();

       attackButtons = new Pane();

        attackButtons.getChildren().addAll(
            createAttackButton(attacks[0], 0, 0.01, 0.77),
            createAttackButton(attacks[1], 1,0.25, 0.77),
            createAttackButton(attacks[2],2, 0.01, 0.89),
            createAttackButton(attacks[3], 3,0.25, 0.89)
        );

        getChildren().add(attackButtons);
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
        Text info = new Text(attack.getDamage() + "/" + attack.getCost());
        info.setFill(Color.rgb(66, 36, 69));
        info.setFont(Font.font(pixelFont.getFamily(), 14));

        info.layoutXProperty().bind(
            bg.fitWidthProperty().subtract(65)
        );

        info.layoutYProperty().bind(
            bg.fitHeightProperty().divide(2).add(6)
        );
        
        text.setFill(Color.rgb(66, 36, 69));
        text.setFont(pixelFont);
        

        text.setLayoutX(37);

        text.layoutYProperty().bind(
            bg.fitHeightProperty().divide(2).add(6)
        );

        button.layoutXProperty().bind(widthProperty().multiply(x));
        button.layoutYProperty().bind(heightProperty().multiply(y));

        button.getChildren().addAll(bg, text, info);

        button.setOnMousePressed(e -> bg.setImage(pressedImg));

        button.setOnMouseReleased(e -> {
            bg.setImage(normalImg);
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

        updateAttackMenu(state.playerMon.id);

        playerPokemon.setImage(loadImage(
            "resources/pokemon/" +
            state.playerMon.type.toLowerCase() + "/" +
            state.playerMon.id + "/" +
            state.playerMon.id + "_pose1.png"
        ));

        enemyPokemon.setImage(loadImage(
            "resources/pokemon/" +
            state.targetMon.type.toLowerCase() + "/" +
            state.targetMon.id + "/" +
            state.targetMon.id + "_pose1.png"
        ));

        double playerHpPercent = state.playerMon.maxHp > 0
            ? (double) state.playerMon.hp / state.playerMon.maxHp
            : 0;

        double playerEnergyPercent = state.playerMon.maxEnergy > 0
            ? (double) state.playerMon.energy / state.playerMon.maxEnergy
            : 0;

        double enemyHpPercent = state.targetMon.maxHp > 0
            ? (double) state.targetMon.hp / state.targetMon.maxHp
            : 0;

        double enemyEnergyPercent = state.targetMon.maxEnergy > 0
            ? (double) state.targetMon.energy / state.targetMon.maxEnergy
            : 0;

        playerHpFill.setWidth(BAR_WIDTH * playerHpPercent);
        playerEnergyFill.setWidth(BAR_WIDTH * playerEnergyPercent);

        enemyHpFill.setWidth(BAR_WIDTH * enemyHpPercent);
        enemyEnergyFill.setWidth(BAR_WIDTH * enemyEnergyPercent);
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
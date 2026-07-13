package ui;
import network.Client;
import gamelogic.BattleState;

//für spielereingaben
public class BattleController {
    private final Client client;
    private BattleView view;

    public BattleController(Client client) {
        this.client = client;
    }

     public void setView(BattleView view) {
        this.view = view;
    }

    public void selectAttack(int slot) {
        System.out.println("Sende Attacke aus Slot " + slot);
        client.sendAtk(slot);
    }

    public void selectPokemon(int slot) {
        client.sendSwitch(slot);
    }

    public void updateBattle(BattleState state) {
        if (view != null) {
            view.updateBattleState(state);
        }
    }
}

package src.network.json;

import java.util.List;
import java.util.ArrayList;
/**
 * This produces a larger Json dependend on the clients actions
 * 
 * @version 30.06.2026
 */
public class BattleStateM extends Message {
    public int turn;
    public int p1HP;
    public int p2HP;
    public List<String> events;

    public BattleStateM(){
        this.type = "battlestate";
        this.events = new ArrayList<>();
    }
}

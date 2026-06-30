package network.json;

/**
 * This produces the following json:
 * "type":"attack"
 * "move":"(f.e.) Ambush"
 * 
 * @version 30.06.2026
 */
public class AttackM extends Message {
    public String move;

    public AttackM(String move){
        this.type = "attack";
        this.move = move;
    }
}

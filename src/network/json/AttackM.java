package src.network.json;

/**
 * This produces the following json:
 * "type":"attack"
 * "move":"(f.e.) Ambush"
 * 
 * @version 30.06.2026
 */
public class AttackM extends Message {
    public int slot;

    public AttackM(int slot){
        this.type = "attack";
        this.slot = slot;
    }
}

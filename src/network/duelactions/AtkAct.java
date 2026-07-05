package src.network.duelactions;

/**
 * represents a stored attack move to be used in game logic
 * @version 30.06.2026
 */
public class AtkAct implements DuelAct{
    public int slot;

    public AtkAct(int slot){
        this.slot = slot;
    }

    public int getMove(){
        return slot;
    }
}

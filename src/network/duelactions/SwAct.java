package src.network.duelactions;

/**
 * represents a stored switch move to be used in game logic
 * @version 30.06.2026
 */
public class SwAct implements DuelAct{
    public int slot;

    public SwAct(int slot){
        this.slot = slot;
    }

    public int getSlot(){
        return slot;
    }
}

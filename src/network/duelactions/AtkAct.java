package network.duelactions;

/**
 * represents a stored attack move to be used in game logic
 * @version 30.06.2026
 */
public class AtkAct implements DuelAct{
    public String move;

    public AtkAct(String move){
        this.move = move;
    }

    public String getMove(){
        return move;
    }
}

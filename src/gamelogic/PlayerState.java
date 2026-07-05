package src.gamelogic;

import src.model.Pokemon;

/**
 * No longer making new mons. One set of mons with one being active
 * @version 05.07.2026
*/

public class PlayerState { // Probably needs a list of the full team + each status
    public int activeSlot;
    public Pokemon[] team;

    public void switchTo(int slot){
        activeSlot = slot;
    }

    public Pokemon getActive(){
        return team[activeSlot];
    }

    public boolean hasHealthyMons(){
        for (Pokemon p : team){
            if (p != null && !p.isDefeated()){
                return true;
            }
        }
        return false;
    }

}

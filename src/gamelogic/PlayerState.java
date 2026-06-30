package gamelogic;

import src.model.Pokemon;

/**
 * @version 30.06.2026
*/

public class PlayerState { // Probably needs a list of the full team + each status
    public Pokemon activeMon;
    public Pokemon[] team;

    public void setActiveMon(int slot){
        Pokemon tempMon = activeMon;
        activeMon = team[slot];
        team[slot] = tempMon;
    }

    public Pokemon getActive(){
        return activeMon;
    }

}

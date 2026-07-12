package gamelogic;

import java.util.ArrayList;
import java.util.List;

public class BattleState {
    public List<String> events = new ArrayList<>();
    public PokemonState playerMon;
    public PokemonState targetMon;
    public BattlePhase phase;
    public boolean battleOver;
    public boolean forcedSwitch;
    public int winner;
    public int turn;

    public BattleState(){
        events = new ArrayList<>();
        phase = BattlePhase.WAITING_ACTION;
        battleOver = false;
        forcedSwitch = false;
        winner = 0;
        turn = 0;
    }

    public BattleState(PlayerState p1, PlayerState p2, int turn){
        this.turn = turn;
        this.playerMon = new PokemonState(p1.getActive());
        this.targetMon = new PokemonState(p2.getActive());

        events.add(p1.getActive().getName() + " entered the arena!");
        events.add(p2.getActive().getName() + " entered the arena!");
        
        phase = BattlePhase.WAITING_ACTION;
    }
}    


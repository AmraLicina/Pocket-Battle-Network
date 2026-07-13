package network.json;

import gamelogic.BattleState;

public class BattleStateM extends Message{
    public BattleState state;

    public BattleStateM(BattleState state){
        this.type = "battle_state";
        this.state = state;
    }

}

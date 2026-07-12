package gamelogic;

import network.duelactions.*;
import org.java_websocket.*;
import network.json.*;
import model.*;
import java.util.*;

/**
 * This Class is the meat and Potatoes of the GameEngine. 
 * Used by the server to calculate the resolution of each turn.

 * Order of priority: 
 * Switch 
 * Priority attack 
 * regular attack (calc order based on speed if both actions have equal prio)
 * 
 * @version 30.06.2026
*/

public final class Battle {

    private static class TurnAct { //helper class
        PlayerState caster;
        PlayerState target;
        DuelAct action;

        public TurnAct(PlayerState caster, PlayerState target, DuelAct action){
            this.caster = caster;
            this.target = target;
            this.action = action;
        }
    }

    private static void autoSwitch(PlayerState ps){ // vorerst wird einfach nächstes Mon geforced, könnte auf Wahl verbessert werden
        for (int i = 0; i < ps.team.length; i++){
            if (ps.team[i] != null && !ps.team[i].isDefeated()){
                ps.switchTo(i);
                return;
            }
        }
    }

    //Helper for resolveTurn
    public static boolean swNeededOrLost(PlayerState ps, BattleState state){
        if (!ps.getActive().isDefeated()){
            return false;
        }

        Pokemon fainted = ps.getActive();
        state.events.add(fainted.getName() + " fainted!");

        if (!ps.hasHealthyMons()){
            return false;
        }

        autoSwitch(ps);

        state.events.add(ps.getActive().getName() + " was sent out!");

        state.forcedSwitch = true;
        state.phase = BattlePhase.SWITCH_SELECT;

        return true;
    }

    public static BattleState resolveTurn(
        Map<WebSocket, DuelAct> actions, 
        PlayerState ps1, PlayerState ps2,
        WebSocket p1Socket, WebSocket p2Socket) {

        DuelAct act1 = actions.get(p1Socket);
        DuelAct act2 = actions.get(p2Socket);
        List<TurnAct> actQueue = detOrder(ps1, ps2, act1, act2);
        BattleState turnResult = new BattleState();

        turnResult.phase = BattlePhase.RESOLVING;

        for (TurnAct action : actQueue){
            if (action.caster.getActive().isDefeated()){ //skip action of defeated mon
                continue;
            }
            execute(action, turnResult);
        }
        boolean p1SwNeeded = swNeededOrLost(ps1, turnResult); 
        boolean p2SwNeeded = swNeededOrLost(ps2, turnResult);

        if (!ps1.hasHealthyMons()){
            turnResult.battleOver = true;
            turnResult.phase = BattlePhase.FINISHED;
            turnResult.winner = 2;
        }        
        if (!ps2.hasHealthyMons()){
            turnResult.battleOver = true;
            turnResult.phase = BattlePhase.FINISHED;
            turnResult.winner = 1;
        }

        if (!turnResult.battleOver && (p1SwNeeded || p2SwNeeded)){
            turnResult.playerMon = new PokemonState(ps1.getActive());
            turnResult.targetMon = new PokemonState(ps2.getActive());
            return turnResult;
        }

        ps1.getActive().regenEnergy();
        ps2.getActive().regenEnergy();

        turnResult.playerMon = new PokemonState(ps1.getActive());
        turnResult.targetMon = new PokemonState(ps2.getActive());        

        return turnResult;        
    }

    private static int detPrio(PlayerState caster, DuelAct act){ // helper for detOrder()
        if (act instanceof SwAct) {
            return 0;
        }
        if (act instanceof AtkAct){
            AtkAct atk = (AtkAct) act;
            Attack attack = caster.getActive().getAttacks()[atk.getMove()];
            if (attack == null) return 666;
            if (attack.getPrio()) return 1;
            return 2;
        }
        return 666; //this happens if things go a nooooooooo :(
    }

    private static List<TurnAct> detOrder( 
    PlayerState ps1, PlayerState ps2,
    DuelAct act1, DuelAct act2) {

        TurnAct ta1 = new TurnAct(ps1, ps2, act1);
        TurnAct ta2 = new TurnAct(ps2, ps1, act2);
        int prio1 = detPrio(ps1, act1);
        int prio2 = detPrio(ps2, act2);
        List<TurnAct> list = new ArrayList<>();

        if (prio1 < prio2){ // Prios untrschiedlich: Switch -> PrioAtk -> Atk
            list.add(ta1);
            list.add(ta2);
        } else if (prio1 > prio2){
            list.add(ta2);
            list.add(ta1);
        } else { // Beides gleiche Prio -> Order based on Speed of active Mons
            if (ps1.getActive().getSpeed() >= ps2.getActive().getSpeed()){
                list.add(ta1);
                list.add(ta2);
            } else {
                list.add(ta2);
                list.add(ta1);
            } 
        }  
        return list;
    }

    private static void doSwap(TurnAct act, BattleState currState){ //helper for execute()
        SwAct sw = (SwAct) act.action;
        
        currState.events.add(act.caster.getActive().getName() + " has been recalled!");
        act.caster.switchTo(sw.getSlot());
        currState.events.add(act.caster.getActive().getName() + " has entered the arena!");
    }
    
    private static void doAtk(TurnAct act, BattleState currState){ //helper for execute()
        AtkAct atk = (AtkAct) act.action;
        
        Attack attack = act.caster.getActive().getAttacks()[atk.getMove()];
        if (attack == null) return; // failsafe

        if (act.caster.getActive().getCurrEn() < attack.getCost()){ // NOT ENOUGH ENERGY
            currState.events.add(act.caster.getActive().getName() + 
            " does not have enough energy to cast " + attack.getName() + "!");  
        return;
        }

        //successful attack! New and improved using typelogic, much wow!
        double dmgMult = TypeLogic.getMultiplier(attack.getType(), act.target.getActive().getType());
        int damage = (int)(attack.getDamage() * dmgMult);

        act.caster.getActive().setEn(attack.getCost());
        act.target.getActive().Damage(damage);

        currState.events.add(act.caster.getActive().getName() + " cast " + attack.getName() + 
        " dealing " + damage + " damage!");

        //attack brutally annihilated the opponent D:
        if (act.target.getActive().isDefeated()){
            currState.events.add(act.target.getActive().getName() + " has been defeated!");
            //NEED SWITCH FORCE
        }
    }

    public static void execute(TurnAct act, BattleState currState){
        if (act.action instanceof SwAct){
            doSwap(act, currState);
            return;
        }
        if (act.action instanceof AtkAct){
            doAtk(act, currState);
            return;
        }
    } 
}
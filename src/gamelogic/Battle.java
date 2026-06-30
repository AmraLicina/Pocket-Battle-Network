package gamelogic;

import src.network.duelactions;
import org.java_websocket.*;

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

    public static BattleState resolveTurn(
        Map<WebSocket, DuelAct> actions, 
        PlayerState ps1, PlayerState ps2,
        WebSocket p1Socket, WebSocket p2Socket) {

        DuelAct act1 = actions.get(p1Socket);
        DuelAct act2 = actions.get(p2Socket);
        List<TurnAct> actQueue = detOrder(ps1, ps2, act1, act2);
        BattleState turnResult = new BattleState();

        for (TurnAct action : actQueue){
            if (ps1.activeMon.isDefeated() || ps2.activeMon.isDefeated()) break;
            execute(action, turnResult);
        }
        if (!ps1.activeMon.isDefeated()){
            ps1.activeMon.regenEnergy();
        }
        if (!ps2.activeMon.isDefeated()){
            ps2.activeMon.regenEnergy();
        }
        return turnResult;        
    }

    private static Attack findAtk(PlayerState caster, String name) { //helper for detPrio()
        for (Attack atk : caster.activeMon.getAttacks()){ // look through all atks
            if (atk.getName().equals(name)) { //atk found
                return atk;
            }
        }
        return null; //OH-OH attack not found 
    }

    private static int detPrio(PlayerState caster, DuelAct act){ // helper for detOrder()
        if (act instanceof SwAct) {
            return 0;
        }
        if (act instanceof AtkAct atk){
            Attack attack = findAtk(caster, atk.getMove());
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
            if (ps1.activeMon.getSpeed() >= ps2.activeMon.getSpeed()){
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
        
        currState.events.add(act.caster.activeMon.getName() + " has been recalled!");
        act.caster.setActiveMon(sw.getSlot());
        currState.events.add(act.caster.activeMon.getName() + " has entered the arena!");
        return;
    }
    
    private static void doAtk(TurnAct act, BattleState currState){ //helper for execute()
        AtkAct atk = (AtkAct) act.action;
        
        Attack attack = findAtk(act.caster, atk.getMove());
        if (attack == null) return; // failsafe

        if (act.caster.activeMon.getCurrEn() < attack.getCost()){ // NOT ENOUGH ENERGY
            currState.events.add(act.caster.activeMon.getName() + 
            " does not have eough energy to cast " + attack.getName() + "!");  
        return;
        }

        //successful attack!
        act.caster.activeMon.setEn(attack.getCost());
        act.target.activeMon.Damage(attack.getDamage());
        currState.events.add(act.caster.activeMon.getName() + " cast " + attack.getName() + 
        " against " + act.target.activeMon.getName());

        //attack brutally annihilated the opponent D:
        if (act.target.activeMon.isDefeated()){
            currState.events.add(act.target.activeMon.getName() + " has been defeated!");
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
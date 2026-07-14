package network;

import gamelogic.*;
import model.*;
//java-websocket-1.6.0
import org.java_websocket.server.WebSocketServer;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.WebSocket;

import java.net.InetSocketAddress;
import java.util.*;
import network.json.*;
import network.duelactions.*;
/**
 * This class represents the server. 
 * 
 * Comms between Server/Client: JSON
 * Server translates JSON to DuelAct
 * Gamelogic handled via the DuelActs in Battle
 * 
 * Utilizes java-websocket-1.6.0.jar 
 * See .vscode/settings.json for more info
 * @version 30.06.2026
 */
public class Server extends WebSocketServer{
    
    //playerlist
    private static class Player{
        WebSocket conn;
        PlayerState state;
        boolean ready = false;
    }
    private final List<Player> trainers = new ArrayList<>();
    
    //recorded actions of current round(map each socket to an action). Used in onMessage()
    private final Map<WebSocket, DuelAct> actions = new HashMap<>();
    
    private boolean battleStarted = false;
    private boolean battleFinished = false;

    private int turnNumber = 0;

    /** 
     * Listen on port for communication. Inet turns portnr to a network address object
    */
    public Server(int port) {
        super(new InetSocketAddress(port)); 
    }

    /** 
     * When connection is attempted: check if lobby full, confirm connection and send welcome
    */
    @Override
    public void onOpen(WebSocket conn, ClientHandshake shake){
        // avoid overfull lobby
        if (trainers.size() >= 2){
            conn.send("{\"type\":\"full\"}");
            conn.close();
            return;
        }
        // valid connection
        Player px = new Player();
        px.conn = conn;
        px.state = new PlayerState(); 
        trainers.add(px);
        conn.send("{\"type\":\"welcome\"}");
        if (trainers.size() == 2){
            broadcast("{\"type\":\"both_connected\"}");
        }
    }

    // helper for onMessage()
    private Player getPlayer(WebSocket conn){
        for (Player p : trainers){
            if (p.conn == conn){
                return p;
            }
        }
        return null;
    }

    /** 
     * Msg received from client: print msg, check for action and add it to moves Map. 
     * Calls finCurrRnd when bot players have selected an action (unfinished).
    */
    @Override
    public void onMessage(WebSocket conn, String msg) {
        if (battleFinished){
            conn.send(Json.GSON.toJson(new ErrorM("Battle is over!")));
            return;
        }

        System.out.println("Received: " + msg); //temp
        
        // //safeguard
        // if (trainers.size() != 2) return;

        Message base = Json.GSON.fromJson(msg, Message.class); // get just type field
        if (base == null || base.type == null){
            conn.send(Json.GSON.toJson(new ErrorM("Message error")));
            return;
        }
        switch(base.type){
            case "join":{ // just a join message
                break;
            }
            case "attack":{ // this is an attack
                if (trainers.size() != 2) {
                    conn.send(Json.GSON.toJson(
                        new ErrorM("Waiting for second player.")
                    ));
                    return;
                }
                AttackM atk = Json.GSON.fromJson(msg, AttackM.class); // get full attack
                Player trainer = getPlayer(conn);
                if (trainer == null) return;
                if (!battleStarted) {
                    conn.send(Json.GSON.toJson(new ErrorM("Battle has not yet started")));
                    return;
                }
                if (actions.containsKey(conn)){
                    conn.send(Json.GSON.toJson(new ErrorM("Already selected an action!")));
                    return;                    
                }
                int slot = atk.slot;
                Attack[] atks = trainer.state.getActive().getAttacks();
                // Check validity of switch act
                if (slot < 0 || slot >= atks.length){
                    conn.send(Json.GSON.toJson(new ErrorM("invalid attack!")));
                    return;                    
                }
                if (atks[slot] == null){
                    conn.send(Json.GSON.toJson(new ErrorM("Non-existent attack!")));
                    return;
                }

                actions.put(conn, new AtkAct(atk.slot)); // save battleaction to actions based on the Json
                conn.send("{\"type\":\"action_received\"}");
                if (actions.size() == 1){
                    conn.send("{\"type\":\"waiting_action\"}");   
                }
                System.out.println("Attak " + atk.slot + " was selected!"); //temp!!
                break;
            }
            case "switch":{ // this is a switch
                if (trainers.size() != 2) {
                    conn.send(Json.GSON.toJson(
                        new ErrorM("Waiting for second player.")
                    ));
                    return;
                }
                SwitchM sw = Json.GSON.fromJson(msg, SwitchM.class); // get full switch
                Player trainer = getPlayer(conn);
                int slot = sw.getSlot();
                // Check validity of switch act
                if (trainer == null) {
                    return;
                }
                if (!battleStarted) {
                    conn.send(Json.GSON.toJson(new ErrorM("Battle has not yet started")));
                    return;
                }
                if (actions.containsKey(conn)){
                    conn.send(Json.GSON.toJson(new ErrorM("Already selected an action!")));
                    return;                    
                }
                if(slot < 0 || slot >= trainer.state.team.length){
                    conn.send(Json.GSON.toJson(new ErrorM("invalid switch!")));
                    return;
                }
                Pokemon target = trainer.state.team[slot]; 
                if (target == null){
                    conn.send(Json.GSON.toJson(new ErrorM("no Pokemon in that slot")));
                    return;
                }
                if (target.isDefeated()){
                    conn.send(Json.GSON.toJson(new ErrorM("This Pokemon is K.O.!")));
                    return;
                }
                if (slot == trainer.state.activeSlot){
                    conn.send(Json.GSON.toJson(new ErrorM("This Pokemon is already active!")));
                    return;                    
                }

                actions.put(conn, new SwAct(slot)); // save battleaction to actions based on the Json
                conn.send("{\"type\":\"action_received\"}");
                if (actions.size() == 1){
                    conn.send("{\"type\":\"waiting_action\"}");   
                }
                System.out.println(sw.slot + "to be sent out!"); //temp!!
                break;
            }
            case "team":{ // team setup received, ready player
                Player trainer = getPlayer(conn);
                if (trainer == null) break;
                if (trainer.ready) {
                    conn.send(Json.GSON.toJson(new ErrorM("Team already selected.")));
                    break;
                }    
                TeamM team = Json.GSON.fromJson(msg, TeamM.class); // get full team
                if (team == null || team.mons == null) {
                    conn.send(Json.GSON.toJson(new ErrorM("invalid team data")));
                    break;
                }
                if (team.mons.length != 3) {
                    conn.send(Json.GSON.toJson(new ErrorM("Invalid Teamsize!")));
                    break;
                }
                Pokemon[] choosen = new Pokemon[3];
                for (int i = 0; i < 3; i++){
                    Pokemon p = Pokedex.getPokemonById(team.mons[i]);
                    if (p == null){
                        conn.send(Json.GSON.toJson(new ErrorM("Unknown Pokemon: " + team.mons[i])));
                        return;
                    }
                    choosen[i] = p;
                }
                trainer.state.team = choosen;
                trainer.state.activeSlot = 0;
                trainer.ready = true;

                System.out.println(
                    "Team accepted. Ready players: " +
                    trainers.stream().filter(p -> p.ready).count() +
                    "/" + trainers.size()
                );

                conn.send(Json.GSON.toJson(new Message("waiting")));
                break;
            }
            default: 
            conn.send(Json.GSON.toJson(new ErrorM("Unknown msg type")));
        } 
        // stream = go through trainer list.  allMatch = if for all elements
        boolean allrdy = !battleStarted && trainers.size() == 2 && trainers.stream().allMatch(p -> p.ready);
        if (allrdy){ // send to all sockets the first state, once
            System.out.println(">>> Battle startet!");
            battleStarted = true;
            turnNumber = 1;
            BattleState initial = new BattleState(trainers.get(0).state, trainers.get(1).state, turnNumber);
            broadcast("{\"type\":\"battle_start\"}");
            

            BattleState player1View = createView(initial, false);
            BattleState player2View = createView(initial, true);
            trainers.get(0).conn.send(Json.GSON.toJson(new BattleStateM(player1View)));
            trainers.get(1).conn.send(Json.GSON.toJson(new BattleStateM(player2View)));
        }
        //check resolveround condition
        if (trainers.size() == 2 && actions.size() == 2) finCurrRnd();
    }    

    /** 
     * When client disconnects: remove client from List and log disconnect.
    */
    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        trainers.removeIf(Player -> Player.conn == conn);
        actions.clear();
        System.out.println("A challenger has disconnected.");

        if (!trainers.isEmpty()){
            trainers.get(0).conn.send(Json.GSON.toJson(new ErrorM("Opponent disconnected")));
        }

        battleStarted = false;
        battleFinished = false;
        System.out.println("Players left: " + trainers.size());

        // if (trainers.isEmpty()){
        //     System.out.println("stopping...");
        //     new Thread(() -> { //benötigt damit stop() nicht onClose() stoppt bevor der Server down ist
        //         try{
        //             Thread.sleep(100);
        //             stop();
        //             System.out.println("No players left, server stopped.");
        //         } catch (InterruptedException e){
        //             e.printStackTrace();
        //         }
        //     }).start();
        // }
    }

    /**
     * When Error occurs: display where error occured and what kind
     */
    @Override
    public void onError(WebSocket conn, Exception err){
        err.printStackTrace();
    }

    /** 
     * When server is booted: confirm successfull startup. 
    */
    @Override
    public void onStart() {
        System.out.println("Booted arena server.");
    }
    
    private BattleState createView(BattleState state, boolean flip){
        BattleState copy = new BattleState(state);
        if (flip){
            PokemonState temp = copy.playerMon;
            copy.playerMon = copy.targetMon;
            copy.targetMon = temp;
        }
        return copy;
    }

    /**
     * This function delegates the actual calculations to Battle.java, 
     * then ships the update to all players.
     */
    private void finCurrRnd(){
        System.out.println("Resolving round...");
        if (actions.size() != 2) return;
        Player p1 = trainers.get(0);
        Player p2 = trainers.get(1);
        BattleState newState = Battle.resolveTurn(actions.get(p1.conn), actions.get(p2.conn), p1.state, p2.state);
        if (newState == null){
            broadcast(Json.GSON.toJson(new ErrorM("Battle calc failed.")));
            actions.clear();
            return;
        }
        newState.turn = turnNumber;        
        turnNumber++;

        // post-calc: ship results to clients        
        BattleState player1View = createView(newState, false);
        BattleState player2View = createView(newState, true);
        trainers.get(0).conn.send(Json.GSON.toJson(new BattleStateM(player1View)));
        trainers.get(1).conn.send(Json.GSON.toJson(new BattleStateM(player2View)));
        
        if (newState.battleOver){
            battleFinished = true;
            Message msg = new Message("battle_finished");
            broadcast(Json.GSON.toJson(msg));
        }
        
        // empty out actions for proper cycling
        actions.clear();
    }
}

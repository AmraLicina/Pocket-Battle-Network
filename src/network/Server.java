package src.network;

import src.gamelogic.*;
import src.model.*;
//java-websocket-1.6.0
import org.java_websocket.server.WebSocketServer;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.WebSocket;

import java.net.InetSocketAddress;
import java.util.*;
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
        px.state = new PlayerState(); //TODO TEAMSELECT TO BE IMPLEMENTED
        trainers.add(px);
        conn.send("{\"type\":\"welcome!\"}");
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
        System.out.println("Received: " + msg); //temp
        
        //safeguard
        if (trainers.size() != 2) return;

        Message base = Json.GSON.fromJson(msg, Message.class); // get just type field
        switch(base.type){
            case "join": // just a join message
                break;
            case "attack": // this is an attack
                AttackM atk = Json.GSON.fromJson(msg, AttackM.class); // get full attack
                actions.put(conn, new AtkAct(atk.slot)); // save battleaction to actions based on the Json
                System.out.println("Attak " + atk.slot + "was selected!"); //temp!!
                break;
            case "switch": // this is a switch
                SwitchM sw = Json.GSON.fromJson(msg, SwitchM.class); // get full switch
                actions.put(conn, new SwAct(sw.getSlot())); // save battleaction to actions based on the Json
                System.out.println(sw.slot + "to be sent out!"); //temp!!
                break;
            case "team": // team setup received, ready player
                Player trainer = getPlayer(conn);
                if (trainer == null) break;
                if (trainer.ready) {
                    conn.send("{\"type\":\"error\",\"message\":\"Team already selected.\"}");
                    break;
                }    
                TeamM team = Json.GSON.fromJson(msg, TeamM.class); // get full team
                Pokemon[] choosen = new Pokemon[team.mons.length];
                for (int i = 0; i < team.mons.length; i++){
                    Pokemon p = Pokedex.getPokemonById(team.mons[i]);
                    if (p == null){ // error
                        return;
                    }
                    choosen[i] = p;
                }
                trainer.state.team = choosen;
                trainer.state.activeSlot = 0;
                trainer.ready = true;
                break;

        } 
        // stream = go through trainer list.  allMatch = if for all elements
        boolean allrdy = trainers.size() == 2 && trainers.stream().allMatch(p -> p.ready);
        if (allrdy){ // send to all sockets
            broadcast("{\"type\":\"battle_start\"}");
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
        actions.remove(conn);
        System.out.println("A challenger has disconnected.");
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
    
    /**
     * This function delegates the actual calculations to Battle.java, 
     * then ships the update to all players.
     */
    private void finCurrRnd(){
        Player p1 = trainers.get(0);
        Player p2 = trainers.get(1);
        BattleState newState = Battle.resolveTurn(actions, p1.state, p2.state, p1.conn, p2.conn);

        // post-calc: ship results to clients
        String kidNamedJason = Json.GSON.toJson(newState);
        for (Player p : trainers){ // for all players in trainer list
            p.conn.send(kidNamedJason);
        }
        
        // empty out actions for proper cycling
        actions.clear();
    }
}


/**
 * Typelogic nicht so effektiv
 * Team-select / Startphase
 * Testklasse
 * Package/Importstruktur
 * other stuff :)
 */
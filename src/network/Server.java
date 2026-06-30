package network;

import src.gamelogic.*;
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
                actions.put(conn, new AtkAct(atk.move)); // save battleaction to actions based on the Json
                System.out.println(atk.move + "was cast!"); //temp!!
                break;
            case "switch": // this is a switch
                SwitchM sw = Json.GSON.fromJson(msg, SwitchM.class); // get full switch
                actions.put(conn, new SwAct(sw.slot)); // save battleaction to actions based on the Json
                System.out.println(sw.slot + "to be sent out!"); //temp!!
                break;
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
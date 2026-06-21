package network;

//java-websocket-1.6.0
import org.java_websocket.server.WebSocketServer;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.WebSocket;

import java.net.InetSocketAddress;
import java.util.*;
/**
 * This class represents the server. Pretty much fully replaced the older version.
 * 
 * Utilizes java-websocket-1.6.0.jar 
 * See .vscode/settings.json for more info
 * @version 21.06.2026
 */
public class Server extends WebSocketServer{
    
    //playerlist
    private static class Player{
        WebSocket conn;
        String move;
    }
    private final List<Player> trainers = new ArrayList<>();
    
    //recorded actions of current round(map each socket to an action). Used in onMessage()
    private final Map<WebSocket, String> moves = new HashMap<>();
    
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
        trainers.add(conn);
        conn.send("{\"type\":\"welcome!\"}");
    }

    /** 
     * Msg received from client: print msg, check for action and add it to moves Map. 
     * Calls finCurrRnd when bot players have selected an action (unfinished).
    */
    @Override
    public void onMessage(WebSocket conn, String msg) {
        System.out.println("Received: " + msg); //temp
        //TODO: add logic for all available actions
        if (msg.contains("\"type\":\"attack\"")){
    //  ---------------------------------
            String act = extractMove(msg); // TODO implement JSON system for msg parsing
    //  ---------------------------------
            moves.put(conn, act);
            if (moves.size() == 2) { // both players have chosen an action -> calc round
                finCurrRnd();
            }
        }
    }

    /** 
     * When client disconnects: remove client from List and log disconnect.
    */
    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        trainers.remove(conn);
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
     * to implement:
     * calc result of round (order based on speed and prio).
     *  ->  mbe: Swap mon > Use item (if implemented) > Prio attack > attack.
     * send result to both players.
     * empty moves List.
     */
    private void finCurrRnd(){
        // TODO implement resolving of round 
    }
}
package network;

//java-websocket-1.6.0
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;
/**
* This class represents the client and communicates with the server via Json messages. 

* Utilizes java-websocket-1.6.0.jar 
* See .vscode/settings.json for more info
* @version 30.06.2026
*/
public class Client{ 
    private WebSocketClient socket;
    
    /**
     * Creates a WebSocket connection to server and defines results of different events
     */
    public void connect(String ip, int port)throws Exception{
        
        socket = new WebSocketClient(new URI("ws://"+ip+":"+port)) {
        
            /** 
            * When connection is established; confirm connection
            */
            @Override
            public void onOpen(ServerHandshake shake){
                System.out.println("Connected to server!");
                sendJoin();            
            }
            
            /** 
            * Msg received from server: print msg (probably temp)
            */
            @Override
            public void onMessage(String msg) {
                System.out.println("Server: " + msg);    
            }
            
            /** 
            * When connetion terminates: Informs client
            */
            @Override
            public void onClose(int code, String reason, boolean remote) {
                System.out.println("Disconnected from server.");
            }
            
            /**
            * When Error occurs: display where error occured and what kind
            */
            @Override
            public void onError(Exception err){
                err.printStackTrace();
            }
        };
        socket.connect();
    }

    
    public void sendMessage(Message msg) { // msg frame
        socket.send(Json.GSON.toJson(msg));
    }

    // Outside of fights
    /**
    * Send a join-msg to the server
    */
    public void sendJoin(){
        sendMessage(new JoinM());
    }

    // during fights
    /**
    * Send an attack-msg to the server
    */
    public void sendAtk(String attack){
        sendMessage(new AttackM(attack));
    }

    /**
    * Send a switch-msg to the server
    */
    public void sendSwitch(int slot){
        sendMessage(new SwitchM(slot));
    }
    
    /**
    * Terminate connection from server
    */
    public void closeClient(){
        socket.close();
    }
}
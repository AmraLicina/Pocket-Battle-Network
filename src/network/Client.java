package network;

//java-websocket-1.6.0
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;
/**
* This class represents the client. Pretty much fully replaced the older version.
* .IO is out.

* Utilizes java-websocket-1.6.0.jar 
* See .vscode/settings.json for more info
* @version 21.06.2026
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
                send("{\"type\":\"join\"}");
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

    /**
    * Send a msg to the server
    */
    public void sendMsg(String msg){
        socket.send(msg);
    }

    /**
    * Terminate connection from server
    */
    public void closeClient(){
        socket.close();
    }
}
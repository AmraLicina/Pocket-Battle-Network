package network;

//java-websocket-1.6.0
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;
import network.json.*;
import gamelogic.BattleState;
import javafx.application.Platform;
import ui.BattleController;
/**
* This class represents the client and communicates with the server via Json messages. 

* Utilizes java-websocket-1.6.0.jar 
* See .vscode/settings.json for more info
* @version 30.06.2026
*/
public class Client{ 
    private WebSocketClient socket;
    private BattleController battleController;
    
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
            * Msg received from server: print msg (TODO: display result sent by server. Prob switch setup again)
            */
            @Override
            public void onMessage(String msg) {
                Message base = Json.GSON.fromJson(msg, Message.class);
                if (base == null || base.type == null) return;
                
                switch(base.type){
                    case "error":
                        ErrorM err = Json.GSON.fromJson(msg, ErrorM.class);
                        System.out.println("Error: " + err.message);    
                        //ShowPopup error please do another act attempt TODO
                        break;
                    case "both_connected":
                        System.out.println("An Opponent appears.");
                        break;    
                    case "welcome":
                        System.out.println("Server recognizes thy presence.");
                        break;
                    case "battle_start":
                        System.out.println("Battle begins!");
                        break;
                    case "action_received":
                        System.out.println("Action accepted");
                        break;
                    case "waiting_action":
                        System.out.println("Awaiting opponent action...");
                        break;
                    case "battle_finished":
                        System.out.println("Battle has concluded!");
                        break;
                    case "waiting":
                        System.out.println("Waiting for opponent");
                        break;  
                    case "battle_state":
                        BattleStateM battle = Json.GSON.fromJson(msg, BattleStateM.class);
                        if (battle == null || battle.state == null) break;
                        BattleState state = battle.state;
                        if (battleController != null) {
                            Platform.runLater(() -> battleController.updateBattle(state));
                        }
                        if (state != null && state.phase != null){
                            System.out.println("Turn " + state.turn);
                            if (state.events != null){
                                for (String event : state.events){
                                    System.out.println(event);
                                }
                            }
                            System.out.println(state.playerMon.name + " HP:" + state.playerMon.hp);
                            System.out.println(state.targetMon.name + " HP:" + state.targetMon.hp);
                        }
                        break;
                }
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
        socket.connectBlocking();
    }
 
    
    public void sendMessage(Message msg) { // msg frame
        if (socket == null || !socket.isOpen()) {
            System.out.println("Nicht mit dem Server verbunden.");
            return;
        }

        socket.send(Json.GSON.toJson(msg));
    }

    // Outside of fights
    /**
    * Send a join-msg to the server
    */
    public void sendJoin(){
        sendMessage(new JoinM());
    }

    public void sendTeam(String[] team) {
        sendMessage(new TeamM(team));
    }

    // during fights
    /**
    * Send an attack-msg to the server
    */
    public void sendAtk(int slot){
        sendMessage(new AttackM(slot));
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

    public void setBattleController(BattleController battleController) {
        this.battleController = battleController;
    }

    public boolean isConnected() {
        return socket != null && socket.isOpen();
    }
}
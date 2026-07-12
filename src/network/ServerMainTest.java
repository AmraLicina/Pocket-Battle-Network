package network;

public class ServerMainTest {
    public static void main(String[] args){
        Server server = new Server(8877);
        server.start();
        
        System.out.println("Server running...");
    }
}


/**
 * To compile all:
 * javac --release 8 -cp "lib/*:." network/*.java gamelogic/*.java model/*.java
 * 
 * java -cp "lib/*:." gamelogic.BattleMainTest
 * 
 * java -cp "lib/*:." network.ServerMainTest
 * 
 * java -cp "lib/*:." network.ClientMainTest
 */
package network;

import java.net.*;
import java.io.*;
/**
 * This class represents the server and is based on the Bealdung echoserver tutorials
 * 
 * @version 11.06.2026
 */
public class Server{
    private ServerSocket pokeServer;
    
    /**
     * booter starts a new server and creates a new thread for each client
     * 
     * @param port is the port the server is to be booted on.
     */
    public void booter(int port) throws IOException{
        pokeServer = new ServerSocket(port);
        while (true) {
            new TrainerClientHandler(pokeServer.accept()).start();
        }   
    }

    /**
     * terminator closes this server.
     */
    public void terminateServer()throws IOException{
        pokeServer.close();
    }

    private static class TrainerClientHandler extends Thread {
        private Socket client;
        private PrintWriter out;
        private BufferedReader in;

        public TrainerClientHandler (Socket trainer) {
            this.client = trainer;
        }

        public void run() {
            try{
                // Output-Stream
                out = new PrintWriter(client.getOutputStream(), true); // true enables autoFlush (clearing the stream) 
                // Input-Stream (Not sure why InputStreamReader is needed)
                in = new BufferedReader(new InputStreamReader(client.getInputStream()));

    //---------------------------Tempecho-------------------------
                String input;
                while ((input = in.readLine()) != null) {
                    if (".".equals(input)) {
                        out.println("buh-bye");
                        break;
                    }
                    out.println(input);
                }
    //---------------------------Tempecho-------------------------

                in.close();
                out.close();
                client.close();            
            } catch(IOException e){
                e.printStackTrace();
            }
        }
        
    }
}
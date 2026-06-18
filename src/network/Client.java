package network;

import java.net.*;
import java.io.*;
/**
 * This class represents the client and is based on the Baeldung echoclient tutorial
 * 
 * @version 11.06.2026
 */
public class Client{ 
    private Socket client;
    private PrintWriter out;
    private BufferedReader in;
    
    /**
     * This method attempts to connect to a specified server 
     * 
     * @param port is the port the client is to connect to.
     * @param ip is the servers name.
     */
    public void attemptConnection(String ip, int port) throws IOException {
        client = new Socket(ip, port); 

        // Output-Stream (Copied from Server.java))
        out = new PrintWriter(client.getOutputStream(), true); 
        // Input-Stream (Not sure why InputStreamReader is needed)
        in = new BufferedReader(new InputStreamReader(client.getInputStream()));
    }   

    /**
     * This method sends a message and returns the servers response.
     */
    public String sendMsg(String msg) throws IOException {
        out.println(msg);
        String resp = in.readLine();
        return resp;
    }

    /**
     * terminator closes this client.
     */
    public void terminateClient()throws IOException{
        out.close();
        in.close();
        client.close();
    }
}
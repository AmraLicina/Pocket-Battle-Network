package src.network.json;

/**
 * This produces the following json:
 * "type":"join"
 * 
 * @version 30.06.2026
 */
public class JoinM extends Message{
    public JoinM() {
        this.type = "join";
    }
}

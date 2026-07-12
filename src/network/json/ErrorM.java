package network.json;

/**
 * This produces the following json:
 * "type":"error"
 * 
 * @version 11.07.2026
 */
public class ErrorM extends Message {
    public String message;

    public ErrorM(String msg){
        this.type = "error";
        this.message = msg;
    }
}

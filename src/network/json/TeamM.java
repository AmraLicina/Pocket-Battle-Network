package src.network.json;

/**
 * This produces the following json:
 * "type":"team"
 * "mons":[
 * "mon1",
 * "mon2" 
 * ]
 * @version 30.06.2026
 */
public class TeamM extends Message {
    public String[] mons;

    public TeamM(String[] mons){
        this.type = "team";
        this.mons = mons;
    }
}

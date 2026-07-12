package network.json;

/**
 * This produces the following json:
 * "type":"switch"
 * "slot":"(f.e.) 2"
 * 
 * @version 30.06.2026
 */
public class SwitchM extends Message {
    public int slot;

    public SwitchM(int slot) {
        this.type = "switch";
        this.slot = slot;
    }

    public int getSlot(){
        return slot;
    }
}

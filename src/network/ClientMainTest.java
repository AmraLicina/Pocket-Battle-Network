package network;

import network.json.TeamM;

public class ClientMainTest {

    public static void main(String[] args) throws Exception {

        Client client = new Client();

        client.connect("10.172.4.86", 8877);

        Thread.sleep(2000);

        client.sendMessage(new TeamM(new String[]{
            "fire1",
            "water1",
            "grass1"
        }));

        /*
         Wait until both players have selected teams
         and battle_start arrives.
        */
        Thread.sleep(5000);

        /*
         Turn 1:
         Both clients should call this.
         Run ClientMainTest twice.
        */
        client.sendAtk(0);

        Thread.sleep(5000);

        /*
         Turn 2
        */
        client.sendAtk(3);

        Thread.sleep(5000);

        /*
         Turn 3
        */
        client.sendAtk(2);

        Thread.sleep(10000);

        client.closeClient();
    }
}
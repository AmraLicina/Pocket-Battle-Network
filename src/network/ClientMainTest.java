package network;

import network.json.TeamM;

public class ClientMainTest {

    public static void main(String[] args) throws Exception {

        Client client = new Client();

        client.connect("localhost", 8877);

        Thread.sleep(1500);

        client.sendMessage(new TeamM(new String[]{
            "fire1",
            "water1",
            "grass1"
        }));

        Thread.sleep(5000);

        client.sendAtk(0);

        Thread.sleep(100000);
    }
}

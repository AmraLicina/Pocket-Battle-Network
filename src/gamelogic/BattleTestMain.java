package gamelogic;

import model.*;
import network.duelactions.*;

public class BattleTestMain {

    public static void main(String[] args) {

        // Create two player states
        PlayerState p1 = new PlayerState();
        PlayerState p2 = new PlayerState();

        p1.team = new Pokemon[]{
            Pokedex.getPokemonById("fire1"),
            Pokedex.getPokemonById("grass1"),
            Pokedex.getPokemonById("water1")
        };

        p2.team = new Pokemon[]{
            Pokedex.getPokemonById("grass2"),
            Pokedex.getPokemonById("water1"),
            Pokedex.getPokemonById("fire2")
        };

        p1.activeSlot = 0;
        p2.activeSlot = 0;

        BattleState result = Battle.resolveTurn(
            new AtkAct(0),
            new AtkAct(0),
            p1,
            p2
        );

        System.out.println("=== TURN " + result.turn + " ===");

        for (String event : result.events) {
            System.out.println(event);
        }

        System.out.println();

        System.out.println("Player:");
        System.out.println("  " + p1.getActive().getName());
        System.out.println("  HP: " + p1.getActive().getHp());
        System.out.println("  EN: " + p1.getActive().getCurrEn());

        System.out.println();

        System.out.println("Opponent:");
        System.out.println("  " + p2.getActive().getName());
        System.out.println("  HP: " + p2.getActive().getHp());
        System.out.println("  EN: " + p2.getActive().getCurrEn());

        if (result.battleOver) {
            System.out.println();
            System.out.println("Battle finished!");
            System.out.println("Winner: Player " + result.winner);
        }
    }
}
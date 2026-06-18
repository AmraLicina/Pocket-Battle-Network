package model;

public class Pokedex {
    public static Pokemon[] getAllPokemon(){
        return new Pokemon[]{

            /*Fairy*/
            new Pokemon("Lumi", Type.FAIRY, 100, new Attack[]{
                new Attack("Fairy Dust", Type.FAIRY, 20),
                new Attack("Moonspark", Type.FAIRY, 30),
                new Attack("Star Beam", Type.FAIRY, 40),
                new Attack("Shadow Wink", Type.DARK, 25)
            }),

            new Pokemon(null, Type.FAIRY, 0, new Attack[]{
                new Attack("Glimmer", Type.FAIRY, 20),
                new Attack("Starlight", Type.FAIRY, 0),
                new Attack(null, null, 0)

            }),

            new Pokemon(null, Type.FAIRY, 0, new Attack[]{
                new Attack("Magic Kiss", Type.FAIRY, 15),
                new Attack(null, Type.FAIRY, 0),
                new Attack(null, null, 0)

            }),

            /*Water*/
            new Pokemon("Pochi", Type.WATER, 90, new Attack[]{
                new Attack("Bubbles", Type.WATER, 20),
                new Attack("Wave Crash", Type.WATER, 30),
                new Attack("Tsunami", Type.WATER, 40)

            }),

            new Pokemon("Kyumi", Type.WATER, 0, new Attack[]{
                new Attack(null, Type.WATER, 0),
                new Attack(null, Type.WATER, 0),
                new Attack(null, Type.WATER, 0)

            }),

            new Pokemon(null, Type.WATER, 0, new Attack[]{
                new Attack(null, Type.WATER, 0),
                new Attack(null, Type.WATER, 0),
                new Attack(null, null, 0)

            }),

            /*Dark*/
            new Pokemon("Noctra", Type.DARK, 100, new Attack[]{
                new Attack("Nightfall", Type.DARK, 15),
                new Attack("Curse", Type.DARK, 30),
                new Attack("Fire Spark", Type.FIRE, 20)

            }),

            new Pokemon(null, Type.DARK, 0, new Attack[]{
                new Attack("Phantom", Type.DARK, 0),
                new Attack(null, Type.DARK, 0),
                new Attack(null, null, 0)

            }),

            new Pokemon(null, Type.DARK, 0, new Attack[]{
                new Attack(null, Type.DARK, 0),
                new Attack(null, Type.DARK, 0),
                new Attack(null, null, 0)

            }),

            /*Fire*/
            new Pokemon(null, Type.FIRE, 0, new Attack[]{
                new Attack("Fire Ball", Type.FIRE, 10),
                new Attack("Inferno", Type.FIRE, 50),
                new Attack(null, null, 0)

            }),

            new Pokemon(null, Type.FIRE, 0, new Attack[]{
                new Attack("null", Type.FIRE, 0),
                new Attack(null, Type.FIRE, 0),
                new Attack(null, null, 0)

            }),

            new Pokemon(null, Type.FIRE, 0, new Attack[]{
                new Attack(null, Type.FIRE, 0),
                new Attack(null, Type.FIRE, 0),
                new Attack(null, null, 0)

            }),

            /*Grass*/
            new Pokemon("Leafy", Type.GRASS, 95, new Attack[]{
                new Attack("Vines", Type.GRASS, 15),
                new Attack("Spores", Type.GRASS, 0),
                new Attack(null, null, 0)

            }),

            new Pokemon(null, Type.GRASS, 0, new Attack[]{
                new Attack(null, Type.GRASS, 0),
                new Attack(null, Type.GRASS, 0),
                new Attack(null, null, 0)

            }),

            new Pokemon(null, Type.GRASS, 0, new Attack[]{
                new Attack(null, Type.GRASS, 0),
                new Attack(null, Type.GRASS, 0),
                new Attack(null, null, 0)

            })
        };

        
    }
}

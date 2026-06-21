package model;

public class Pokedex { // Robin: Habe paar Ideen als Kommentare geschrieben ^^
    public static Pokemon[] getAllPokemon(){
        return new Pokemon[]{

            /**
             * "Signet"
             * "Starfall/Comet", Type.FIRE, 40 (should be expensive)
             * "Moonlight guard", Type.FAIRY, 0 (temp defense increase) 
             */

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

            /**
             *  "Riptide", Type.WATER, 25 (Prio-attack)
             *  "Dambreaker", Type.WATER, 20 (reduce defense of opponent)
             *  "Refract", Type.WATER, 0 (reduce acc of opponent)
             */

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

            /** 
             * "Umbra"
             * "Shade"
             * "Event Horizon", Type.DARK, 0 (opponent cannot switch out)
             * "Ambush", Type.DARK, 20 (Prio attack)
             * "Desecrate", Type.DARK, 20(40 if opponent below 50% hp)
            */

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
            
            /** 
             * "Molterra"
             * "Magmite"
             * "Melt", Type.FIRE, 10 (reduce defense, mbe cause burn)
             * "Smog", Type.DARK, 0 (reduce acc, spd)
             * "Blue Flame", Type.FIRE, 40 (high dmg but reduce self speed)
            */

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

            /**
             * "Sprout"
             * "Emergency Orange", Type.GRASS, 0 (heal self, %-based?)
             * "Coconut toss", Type.GRASS, 15 (flinch chance)
             * "Poisoned apple", Type.GRASS, 10 (poison chance)
             * "Optional Starfruit", Type.GRASS, 0 (chance for a bonus in either spd, atk, def)
             */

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

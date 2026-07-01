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
            new Pokemon("fairy1", "Lumi", Type.FAIRY, 100, new Attack[]{
                new Attack("Fairy Dust", Type.FAIRY, 20, 10, false),
                new Attack("Shadow Wink", Type.DARK, 25, 15, false),
                new Attack("Star Beam", Type.FAIRY, 40, 30, false)
            }, 80, 100, 15),

            new Pokemon("fairy2", "name", Type.FAIRY, 100, new Attack[]{
                new Attack("Glimmer", Type.FAIRY, 20, 10, false),
                new Attack("Moonspark", Type.FAIRY, 30, 20, false),
                new Attack("Starlight", Type.FAIRY, 40, 30, false) 

            },80, 100, 15),

            new Pokemon("fairy3","XXXX", Type.FAIRY, 0, new Attack[]{
                new Attack("Magic Kiss", Type.FAIRY, 15, 10, false),
                new Attack("XXX", Type.FAIRY, 25, 20, false),
                new Attack("XXX", Type.FAIRY, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("fairy4", "XXXX", Type.FAIRY, 0, new Attack[]{
                new Attack("XXXX", Type.FAIRY, 15, 5, false),
                new Attack("XXXX", Type.FAIRY, 30, 20, false),
                new Attack("XXXX", Type.FAIRY, 45, 35, false)

            }, 80, 100, 15),

            /**
             *  "Riptide", Type.WATER, 25 (Prio-attack)
             *  "Dambreaker", Type.WATER, 20 (reduce defense of opponent)
             *  "Refract", Type.WATER, 0 (reduce acc of opponent)
             */

            /*Water*/
            new Pokemon("water1", "Pochi", Type.WATER, 90, new Attack[]{
                new Attack("Bubbles", Type.WATER, 20, 10, false),
                new Attack("Wave Crash", Type.WATER, 30, 20, false),
                new Attack("Tsunami", Type.WATER, 40, 30, false)

            },  80, 100, 15),

            new Pokemon("water2", "Kyumi", Type.WATER, 0, new Attack[]{
                new Attack("XXXX", Type.WATER, 0, 0, false),
                new Attack("XXXX", Type.WATER, 0, 0, false),
                new Attack("XXXX", Type.WATER, 0, 0, false)

            },80, 100, 15),

            new Pokemon("water3", "XXXX", Type.WATER, 0, new Attack[]{
                new Attack("XXXX", Type.WATER, 0, 0, false),
                new Attack("XXXX", Type.WATER, 0, 0, false),
                new Attack("XXXX", Type.WATER, 0, 0, false)

            }, 80, 100, 15),

            new Pokemon("water4", "XXXX", Type.WATER, 0, new Attack[]{
                new Attack("XXXX", Type.WATER, 0, 0, false),
                new Attack("XXXX", Type.WATER, 0, 0, false),
                new Attack("XXXX", Type.WATER, 0, 0, false)

            }, 80, 100, 15),

            /** 
             * "Umbra"
             * "Shade"
             * "Event Horizon", Type.DARK, 0 (opponent cannot switch out)
             * "Ambush", Type.DARK, 20 (Prio attack)
             * "Desecrate", Type.DARK, 20(40 if opponent below 50% hp)
            */

            /*Dark*/
            new Pokemon("dark1", "Noctra", Type.DARK, 100, new Attack[]{
                new Attack("Nightfall", Type.DARK, 15, 5, false),
                new Attack("Curse", Type.DARK, 30, 20, false),
                new Attack("Fire Spark", Type.FIRE, 20, 10, false)

            }, 80, 100, 15),

            new Pokemon("dark2", "XXXX", Type.DARK, 0, new Attack[]{
                new Attack("Phantom", Type.DARK, 0, 0, false),
                new Attack("XXXX", Type.DARK, 0, 0, false),
                new Attack("XXXX", Type.DARK, 0, 0, false)

            },80,100, 15),

            new Pokemon("dark3", "XXXX", Type.DARK, 0, new Attack[]{
                new Attack("Phantom", Type.DARK, 0, 0, false),
                new Attack("XXXX", Type.DARK, 0, 0, false),
                new Attack("XXXX", Type.DARK, 0, 0, false)

            },80,100, 15),


            new Pokemon("dark4", "XXXX", Type.DARK, 0, new Attack[]{
                new Attack("Phantom", Type.DARK, 0, 0, false),
                new Attack("XXXX", Type.DARK, 0, 0, false),
                new Attack("XXXX", Type.DARK, 0, 0, false)

            },80,100, 15),


            /** 
             * "Molterra"
             * "Magmite"
             * "Melt", Type.FIRE, 10 (reduce defense, mbe cause burn)
             * "Smog", Type.DARK, 0 (reduce acc, spd)
             * "Blue Flame", Type.FIRE, 40 (high dmg but reduce self speed)
            */

            /*Fire*/ 
            new Pokemon("fire1", "XXXX", Type.FIRE, 0, new Attack[]{
                new Attack("Fire Ball", Type.FIRE, 10, 5, false),
                new Attack("Inferno", Type.FIRE, 50, 40, false),
                new Attack("XXXX", Type.FIRE, 0, 0, false)

            }, 80, 100, 15),

            new Pokemon("fire2", "XXXX", Type.FIRE, 0, new Attack[]{
                new Attack("XXXX", Type.FIRE, 0, 0, false),
                new Attack("XXXX", Type.FIRE, 0, 0, false),
                new Attack("XXXX", Type.FIRE, 0, 0, false)

            }, 80, 100, 15),

            new Pokemon("fire3", "XXXX", Type.FIRE, 0, new Attack[]{
                new Attack("XXXX", Type.FIRE, 0, 0, false),
                new Attack("XXXX", Type.FIRE, 0, 0, false),
                new Attack("XXXX", Type.FIRE, 0, 0, false)

            }, 80, 100, 15),

            new Pokemon("fire4", "XXXX", Type.FIRE, 0, new Attack[]{
                new Attack("XXXX", Type.FIRE, 0, 0, false),
                new Attack("XXXX", Type.FIRE, 0, 0, false),
                new Attack("XXXX", Type.FIRE, 0, 0, false)

            }, 80, 100, 15),

            /**
             * "Sprout"
             * "Emergency Orange", Type.GRASS, 0 (heal self, %-based?)
             * "Coconut toss", Type.GRASS, 15 (flinch chance)
             * "Poisoned apple", Type.GRASS, 10 (poison chance)
             * "Optional Starfruit", Type.GRASS, 0 (chance for a bonus in either spd, atk, def)
             */

            /*Grass*/
            new Pokemon("grass1","Leafy", Type.GRASS, 95, new Attack[]{
                new Attack("Vines", Type.GRASS, 15, 5, false),
                new Attack("Spores", Type.GRASS, 0, 0, false),
                new Attack("XXXX", Type.GRASS, 0, 0, false)

            }, 80, 100, 15),

            new Pokemon("grass2", "XXXX", Type.GRASS, 0, new Attack[]{
                new Attack("XXXX", Type.GRASS, 0, 0, false),
                new Attack("XXXX", Type.GRASS, 0, 0, false),
                new Attack("XXXX", Type.GRASS, 0, 0, false)

            }, 80, 100, 15),

            new Pokemon("grass3", "XXXX", Type.GRASS, 0, new Attack[]{
                new Attack("XXXX", Type.GRASS, 0, 0, false),
                new Attack("XXXX", Type.GRASS, 0, 0, false),
                new Attack("XXXX", Type.GRASS, 0, 0, false)

            }, 80, 100, 15),

            new Pokemon("grass4", "XXXX", Type.GRASS, 0, new Attack[]{
                new Attack("XXXX", Type.GRASS, 0, 0, false),
                new Attack("XXXX", Type.GRASS, 0, 0, false),
                new Attack("XXXX", Type.GRASS, 0, 0, false)

            }, 80, 100, 15),
        };

        
    }

    public static Pokemon getPokemonById(String id) {
        for (Pokemon p : getAllPokemon()) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }
}

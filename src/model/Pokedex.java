package model;

public class Pokedex {
    public static Pokemon[] getAllPokemon(){
        return new Pokemon[]{

            /**
             * "Signet"
             * "Starfall/Comet", Type.FIRE, 40 (should be expensive)
             * "Moonlight guard", Type.FAIRY, 0 (temp defense increase) 
             */

            /*Fairy*/
            new Pokemon("fairy1", "Lumi", Type.FAIRY, 95, new Attack[]{
                new Attack("Fairy Dust", Type.FAIRY, 11, 9, true),
                new Attack("Cute Wink", Type.FAIRY, 18, 16, false),
                new Attack("Star Beam", Type.FAIRY, 28, 30, false),
                new Attack("Flower Spiral", Type.FAIRY, 38, 50, false)
            }, 90, 105, 20),

            new Pokemon("fairy2", "Twinky", Type.FAIRY, 90, new Attack[]{
                new Attack("Glimmer", Type.FAIRY, 13, 11, true),
                new Attack("Moonspark", Type.FAIRY, 21, 19, false),
                new Attack("Starlight", Type.FAIRY, 31, 34, false),
                new Attack("Floral Burst", Type.FAIRY, 41, 55, false)
            }, 95, 100, 20),

            new Pokemon("fairy3", "Niffy", Type.FAIRY, 100, new Attack[]{
                new Attack("Magic Kiss", Type.FAIRY, 10, 7, true),
                new Attack("Candy Punch", Type.FAIRY, 19, 15, false),
                new Attack("Beauty Sleep", Type.FAIRY, 26, 25, false),
                new Attack("Twinkle Bite", Type.FAIRY, 35, 43, false)
            }, 80, 110, 20),

            new Pokemon("fairy4", "Shyla", Type.FAIRY, 105, new Attack[]{
                new Attack("Aura Burst", Type.FAIRY, 12, 10, true),
                new Attack("Dream Dance", Type.FAIRY, 22, 21, false),
                new Attack("Stardust Eyes", Type.FAIRY, 30, 35, false),
                new Attack("Spirit Voice", Type.FAIRY, 43, 60, false)
            }, 75, 115, 20),

            /**
             *  "Riptide", Type.WATER, 25 (Prio-attack)
             *  "Dambreaker", Type.WATER, 20 (reduce defense of opponent)
             *  "Refract", Type.WATER, 0 (reduce acc of opponent)
             */

            /*Water*/
           new Pokemon("water1", "Pochi", Type.WATER, 110, new Attack[]{
                new Attack("Bubbles", Type.WATER, 10, 8, true),
                new Attack("Wave Crash", Type.WATER, 20, 18, false),
                new Attack("Deep Dive", Type.WATER, 29, 31, false),
                new Attack("Tsunami", Type.WATER, 39, 52, false)
            }, 70, 110, 20),

            new Pokemon("water2", "Kyumi", Type.WATER, 105, new Attack[]{
                new Attack("Poison Dart", Type.WATER, 12, 10, true),
                new Attack("Camouflage", Type.WATER, 16, 12, false),
                new Attack("Hydro Hop", Type.WATER, 25, 24, false),
                new Attack("Toxic Tounge", Type.WATER, 36, 46, false)
            }, 75, 110, 20),

            new Pokemon("water3", "Jelly", Type.WATER, 100, new Attack[]{
                new Attack("Blue Glow", Type.WATER, 9, 6, true),
                new Attack("Ink Bomb", Type.WATER, 18, 14, false),
                new Attack("Water Wheel", Type.WATER, 27, 26, false),
                new Attack("Sting", Type.WATER, 37, 47, false)
            }, 65, 120, 25),

            new Pokemon("water4", "Pingu", Type.WATER, 115, new Attack[]{
                new Attack("Splash", Type.WATER, 9, 7, true),
                new Attack("Ice Dash", Type.WATER, 19, 17, false),
                new Attack("Aqua Claw", Type.WATER, 30, 33, false),
                new Attack("Cold Rain", Type.WATER, 40, 56, false)
            }, 70, 110, 20),

            /** 
             * "Umbra"
             * "Shade"
             * "Event Horizon", Type.DARK, 0 (opponent cannot switch out)
             * "Ambush", Type.DARK, 20 (Prio attack)
             * "Desecrate", Type.DARK, 20(40 if opponent below 50% hp)
            */

            /*Dark*/
            new Pokemon("dark1", "Noctra", Type.DARK, 90, new Attack[]{
                new Attack("Nightfall", Type.DARK, 13, 11, true),
                new Attack("Void Bite", Type.DARK, 23, 21, false),
                new Attack("Curse", Type.DARK, 30, 34, false),
                new Attack("Ambush", Type.DARK, 39, 52, false)
            }, 100, 95, 15),

            new Pokemon("dark2", "Dusk", Type.DARK, 95, new Attack[]{
                new Attack("Viper Strike", Type.DARK, 12, 10, true),
                new Attack("Chaos Fangs", Type.DARK, 21, 18, false),
                new Attack("Dark Venom", Type.DARK, 29, 31, false),
                new Attack("Energy Drain", Type.DARK, 37, 48, false)
            }, 95, 100, 15),

            new Pokemon("dark3", "Nyx", Type.DARK, 85, new Attack[]{
                new Attack("Phantom", Type.DARK, 14, 12, true),
                new Attack("Shadow Touch", Type.DARK, 22, 20, false),
                new Attack("Eclipse Call", Type.DARK, 31, 35, false),
                new Attack("Scare", Type.DARK, 40, 57, false)
            }, 105, 90, 15),

            new Pokemon("dark4", "Cora", Type.DARK, 90, new Attack[]{
                new Attack("Moon Curse", Type.DARK, 11, 8, true),
                new Attack("Soul Drain", Type.DARK, 20, 17, false),
                new Attack("Black Wing", Type.DARK, 30, 32, false),
                new Attack("Vampire Screech", Type.DARK, 42, 58, false)
            }, 90, 105, 15),


            /** 
             * "Molterra"
             * "Magmite"
             * "Melt", Type.FIRE, 10 (reduce defense, mbe cause burn)
             * "Smog", Type.DARK, 0 (reduce acc, spd)
             * "Blue Flame", Type.FIRE, 40 (high dmg but reduce self speed)
            */

            /*Fire*/ 
            new Pokemon("fire1", "Pyro", Type.FIRE, 85, new Attack[]{
                new Attack("Fire Ball", Type.FIRE, 14, 12, true),
                new Attack("Blaze Kick", Type.FIRE, 25, 23, false),
                new Attack("Melt", Type.FIRE, 34, 38, false),
                new Attack("Inferno", Type.FIRE, 45, 65, false)
            }, 95, 90, 15),

            new Pokemon("fire2", "Fenix", Type.FIRE, 90, new Attack[]{
                new Attack("Burning Wing", Type.FIRE, 12, 10, true),
                new Attack("Flame Dive", Type.FIRE, 22, 20, false),
                new Attack("Phoenix Rise", Type.FIRE, 30, 33, false),
                new Attack("Heat Wave", Type.FIRE, 40, 54, false)
            }, 90, 95, 15),

            new Pokemon("fire3", "Drakon", Type.FIRE, 95, new Attack[]{
                new Attack("Dragon Fury", Type.FIRE, 11, 9, true),
                new Attack("Spark Breath", Type.FIRE, 20, 18, false),
                new Attack("Fire Absorb", Type.FIRE, 31, 35, false),
                new Attack("Meteor Blast", Type.FIRE, 43, 60, false)
            }, 85, 100, 15),

            new Pokemon("fire4", "Pandra", Type.FIRE, 100, new Attack[]{
                new Attack("Burning Tail", Type.FIRE, 10, 8, true),
                new Attack("Heat Paw", Type.FIRE, 19, 16, false),
                new Attack("Wildfire", Type.FIRE, 28, 29, false),
                new Attack("Blaze Rush", Type.FIRE, 38, 49, false)
            }, 80, 105, 15),

            /**
             * "Sprout"
             * "Emergency Orange", Type.GRASS, 0 (heal self, %-based?)
             * "Coconut toss", Type.GRASS, 15 (flinch chance)
             * "Poisoned apple", Type.GRASS, 10 (poison chance)
             * "Optional Starfruit", Type.GRASS, 0 (chance for a bonus in either spd, atk, def)
             */

            /*Grass*/
            new Pokemon("grass1", "Nori", Type.GRASS, 100, new Attack[]{
                new Attack("Vines", Type.GRASS, 10, 7, true),
                new Attack("Spores", Type.GRASS, 18, 14, false),
                new Attack("Wild Claw", Type.GRASS, 27, 26, false),
                new Attack("Releaf", Type.GRASS, 36, 44, false)
            }, 75, 120, 25),

            new Pokemon("grass2", "Twig", Type.GRASS, 95, new Attack[]{
                new Attack("Razor Thorns", Type.GRASS, 12, 9, true),
                new Attack("Seed Bomb", Type.GRASS, 20, 17, false),
                new Attack("Root Trap", Type.GRASS, 29, 30, false),
                new Attack("Photosynthesis", Type.GRASS, 38, 48, false)
            }, 80, 115, 25),

            new Pokemon("grass3", "Mossy", Type.GRASS, 105, new Attack[]{
                new Attack("Leaf Hop", Type.GRASS, 9, 6, true),
                new Attack("Grass Kick", Type.GRASS, 17, 13, false),
                new Attack("Bloom", Type.GRASS, 26, 24, false),
                new Attack("Regrow", Type.GRASS, 35, 41, false)
            }, 70, 125, 25),

            new Pokemon("grass4", "Clover", Type.GRASS, 110, new Attack[]{
                new Attack("Bamboo Shot", Type.GRASS, 10, 7, true),
                new Attack("Panda Punch", Type.GRASS, 18, 15, false),
                new Attack("Forest Slam", Type.GRASS, 28, 28, false),
                new Attack("Hibernate", Type.GRASS, 37, 47, false)
            }, 65, 130, 30)
        };

        
    }

    public static Pokemon getPokemonById(String id) {
        for (Pokemon p : getAllPokemon()) {
            if (p.getId().equals(id)) {
                return new Pokemon(p);
            }
        }
        return null;
    }
}

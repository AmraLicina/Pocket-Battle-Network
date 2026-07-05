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
                new Attack("Shadow Wink", Type.FAIRY, 25, 15, false),
                new Attack("Star Beam", Type.FAIRY, 40, 30, false),
                new Attack("Flower Spiral", Type.FAIRY, 40, 30, false)
            }, 80, 100, 15),

            new Pokemon("fairy2", "Twinky", Type.FAIRY, 100, new Attack[]{
                new Attack("Glimmer", Type.FAIRY, 20, 10, false),
                new Attack("Moonspark", Type.FAIRY, 30, 20, false),
                new Attack("Starlight", Type.FAIRY, 40, 30, false) ,
                new Attack("Floral Healing", Type.FAIRY, 40, 30, false)

            },80, 100, 15),

            new Pokemon("fairy3","Niffy", Type.FAIRY, 0, new Attack[]{
                new Attack("Magic Kiss", Type.FAIRY, 15, 10, false),
                new Attack("Candy Punch", Type.FAIRY, 25, 20, false),
                new Attack("Beauty Sleep", Type.FAIRY, 40, 30, false),
                new Attack("Twinkle Bite", Type.FAIRY, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("fairy4", "Shyla", Type.FAIRY, 0, new Attack[]{
                new Attack("Aura Burst", Type.FAIRY, 15, 5, false),
                new Attack("Dream Dance", Type.FAIRY, 30, 20, false),
                new Attack("Spirit Voice", Type.FAIRY, 45, 35, false),
                new Attack("Stardust Eyes", Type.FAIRY, 40, 30, false)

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
                new Attack("Tsunami", Type.WATER, 40, 30, false),
                new Attack("Deep Dive", Type.WATER, 40, 30, false)

            },  80, 100, 15),

            new Pokemon("water2", "Kyumi", Type.WATER, 0, new Attack[]{
                new Attack("Poison Dart", Type.WATER, 0, 0, false),
                new Attack("Camouflage", Type.WATER, 0, 0, false),
                new Attack("Hydro Hop", Type.WATER, 0, 0, false),
                new Attack("Toxic Tounge", Type.WATER, 40, 30, false)

            },80, 100, 15),

            new Pokemon("water3", "Jelly", Type.WATER, 0, new Attack[]{
                new Attack("Ink Bomb", Type.WATER, 0, 0, false),
                new Attack("Water Wheel", Type.WATER, 0, 0, false),
                new Attack("Blue Glow", Type.WATER, 0, 0, false),
                new Attack("Sting", Type.WATER, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("water4", "Pingu", Type.WATER, 0, new Attack[]{
                new Attack("Splash", Type.WATER, 0, 0, false),
                new Attack("Ice Dash", Type.WATER, 0, 0, false),
                new Attack("Aqua Claw", Type.WATER, 0, 0, false),
                new Attack("Cold Rain", Type.WATER, 40, 30, false)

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
                new Attack("Void Bite", Type.DARK, 20, 10, false),
                new Attack("Ambush", Type.DARK, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("dark2", "Dusk", Type.DARK, 0, new Attack[]{
                new Attack("Viper Strike", Type.DARK, 0, 0, false),
                new Attack("Chaos Fangs", Type.DARK, 0, 0, false),
                new Attack("Dark Venom", Type.DARK, 0, 0, false),
                new Attack("Energy Drain", Type.DARK, 40, 30, false)

            },80,100, 15),

            new Pokemon("dark3", "Nyx", Type.DARK, 0, new Attack[]{
                new Attack("Phantom", Type.DARK, 0, 0, false),
                new Attack("Eclipse Call", Type.DARK, 0, 0, false),
                new Attack("Shadow Touch", Type.DARK, 0, 0, false),
                new Attack("Scare", Type.DARK, 40, 30, false)

            },80,100, 15),


            new Pokemon("dark4", "Cora", Type.DARK, 0, new Attack[]{
                new Attack("Moon Curse", Type.DARK, 0, 0, false),
                new Attack("Soul Drain", Type.DARK, 0, 0, false),
                new Attack("Black Wing", Type.DARK, 0, 0, false),
                new Attack("Vampire Screech", Type.DARK, 40, 30, false)

            },80,100, 15),


            /** 
             * "Molterra"
             * "Magmite"
             * "Melt", Type.FIRE, 10 (reduce defense, mbe cause burn)
             * "Smog", Type.DARK, 0 (reduce acc, spd)
             * "Blue Flame", Type.FIRE, 40 (high dmg but reduce self speed)
            */

            /*Fire*/ 
            new Pokemon("fire1", "Pyro", Type.FIRE, 0, new Attack[]{
                new Attack("Fire Ball", Type.FIRE, 10, 5, false),
                new Attack("Inferno", Type.FIRE, 50, 40, false),
                new Attack("Blaze Kick", Type.FIRE, 0, 0, false),
                new Attack("Melt", Type.FIRE, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("fire2", "Fenix", Type.FIRE, 0, new Attack[]{
                new Attack("Burning Wing", Type.FIRE, 0, 0, false),
                new Attack("Flame Dive", Type.FIRE, 0, 0, false),
                new Attack("Phoenix Rise", Type.FIRE, 0, 0, false),
                new Attack("Heat Wave", Type.FIRE, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("fire3", "Drakon", Type.FIRE, 0, new Attack[]{
                new Attack("Dragon Fury", Type.FIRE, 0, 0, false),
                new Attack("Ancient Flame", Type.FIRE, 0, 0, false),
                new Attack("Meteor Blast", Type.FIRE, 0, 0, false),
                new Attack("Fire Absorb", Type.FIRE, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("fire4", "Pandra", Type.FIRE, 0, new Attack[]{
                new Attack("Burning Tail", Type.FIRE, 0, 0, false),
                new Attack("Heat Paw", Type.FIRE, 0, 0, false),
                new Attack("Blaze Rush", Type.FIRE, 0, 0, false),
                new Attack("Healflame", Type.FIRE, 40, 30, false)

            }, 80, 100, 15),

            /**
             * "Sprout"
             * "Emergency Orange", Type.GRASS, 0 (heal self, %-based?)
             * "Coconut toss", Type.GRASS, 15 (flinch chance)
             * "Poisoned apple", Type.GRASS, 10 (poison chance)
             * "Optional Starfruit", Type.GRASS, 0 (chance for a bonus in either spd, atk, def)
             */

            /*Grass*/
            new Pokemon("grass1","Nori", Type.GRASS, 95, new Attack[]{
                new Attack("Vines", Type.GRASS, 15, 5, false),
                new Attack("Spores", Type.GRASS, 0, 0, false),
                new Attack("Wild Claw", Type.GRASS, 0, 0, false),
                new Attack("Releaf", Type.GRASS, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("grass2", "Twig", Type.GRASS, 0, new Attack[]{
                new Attack("Razor Thorns", Type.GRASS, 0, 0, false),
                new Attack("Seed Bomb", Type.GRASS, 0, 0, false),
                new Attack("Root Trap", Type.GRASS, 0, 0, false),
                new Attack("Photosynthesis", Type.GRASS, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("grass3", "Mossy", Type.GRASS, 0, new Attack[]{
                new Attack("Leaf Hop", Type.GRASS, 0, 0, false),
                new Attack("Grass Kick", Type.GRASS, 0, 0, false),
                new Attack("Bloom", Type.GRASS, 0, 0, false),
                new Attack("Regrow", Type.GRASS, 40, 30, false)

            }, 80, 100, 15),

            new Pokemon("grass4", "Clover", Type.GRASS, 0, new Attack[]{
                new Attack("Bamboo Shot", Type.GRASS, 0, 0, false),
                new Attack("Panda Punch", Type.GRASS, 0, 0, false),
                new Attack("Forest Slam", Type.GRASS, 0, 0, false),
                new Attack("Hibernate", Type.GRASS, 40, 30, false)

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

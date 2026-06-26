package gamelogic;
import model.Type;

public class TypeLogic {
    public static double getMuliplier(Type attacker, Type defender){
        if(attacker == Type.WATER && defender == Type.FIRE){
            return 2.0;
        }
        if(attacker == Type.FIRE && defender == Type.GRASS){
            return 2.0;
        }
        if(attacker == Type.GRASS && defender == Type.DARK){
            return 2.0;
        }
        if(attacker == Type.DARK && defender == Type.FAIRY){
            return 2.0;
        }
        if(attacker == Type.FAIRY && defender == Type.WATER){
            return 2.0;
        }
        //normaler Schaden
        return 1.0;

        /*nicht so effektiv ergänzen ?? return 0.5;
        att < def
        WATER < DARK
        FIRE < WATER
        GRASS < FIRE
        FAIRY < GRASS
        DARK < FAIRY
        */
    }
}

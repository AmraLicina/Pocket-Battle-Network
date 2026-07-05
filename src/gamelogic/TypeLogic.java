package src.gamelogic;

import src.model.Type;

public class TypeLogic {
    public static double getMuliplier(Type attacker, Type defender){
        //sehr effektiv
        if(attacker == Type.WATER && defender == Type.FIRE) return 2.0;
        
        if(attacker == Type.FIRE && defender == Type.GRASS) return 2.0;
        
        if(attacker == Type.GRASS && defender == Type.DARK) return 2.0;
        
        if(attacker == Type.DARK && defender == Type.FAIRY) return 2.0;
        
        if(attacker == Type.FAIRY && defender == Type.WATER) return 2.0;
        //reduzierter Schaden
        if(defender == Type.WATER && attacker == Type.FIRE) return 0.5;
        
        if(defender == Type.FIRE && attacker == Type.GRASS) return 0.5;
        
        if(defender == Type.FAIRY && attacker == Type.DARK) return 0.5;
        
        if(defender == Type.GRASS && attacker == Type.FAIRY) return 0.5;
        
        if(defender == Type.DARK && attacker == Type.WATER) return 0.5;
        //normaler Schaden
        return 1.0;
    }
}

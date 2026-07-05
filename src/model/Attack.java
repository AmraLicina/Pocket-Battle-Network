package src.model;

/**
 * @version 30.06.2026
*/

public class Attack {
    private String name;
    private Type type;
    private int damage;
    private int cost;
    private boolean priority;
    /*noch ergänzen 
    trefferquote - xx% trefferchance
    */
    public Attack(String name, Type type, int damage, int cost, boolean prio){
        this.name = name;
        this.type = type;
        this.damage = damage;
        this.cost = cost;
        this.priority = prio;
    }

    public String getName(){
        return name;
    }

    public Type getType(){
        return type;
    }
    
    public int getDamage(){
        return damage;
    }

    public int getCost(){
        return cost;
    }

    public boolean getPrio(){
        return priority;
    }

    @Override
    public String toString(){
        return name + " (" + type + ", " + damage + " DMG)";
    }
}

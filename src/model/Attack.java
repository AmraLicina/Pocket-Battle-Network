package model;

public class Attack {
    private String name;
    private Type type;
    private int damage;
    /*noch ergänzen 
    cost - kosten die eine attacke verbraucht
    energy - eine pokemon hat bspw. 50 energy 
            und jede attake verbraucht pro attacke biscchen energy(cost)
    oder
    trefferquote - xx% trefferchance
    */
    public Attack(String name, Type type, int damage){
        this.name = name;
        this.type = type;
        this.damage = damage;
    }
}

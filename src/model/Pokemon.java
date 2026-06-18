package model;

public class Pokemon {
    private String name;
    private Type type;
    private int maxHP;
    private int hp;
    private Attack[] attacks;

    public Pokemon(String name, Type type, int maxHP, Attack[] attacks){
        this.name = name;
        this.type = type;
        this.maxHP = maxHP;
        this.hp = maxHP;
        this.attacks = attacks;
    }

    public String getName(){
        return name;
    }
    public Type getType(){
        return type;
    }
    public int getMayHP(){
        return maxHP;
    }
    public int getHp(){
        return hp;
    }
    public Attack[] getAttacks(){
        return attacks;
    }

    public void Damage(int damage){
        hp -= damage;
        if(hp < 0){
            hp = 0;
        }
    }

    public boolean isDefeated(){
        return hp == 0;
    }
    
}

package src.model;

/**
 * @version 30.06.2026
*/

public class Pokemon {
    private String id;
    private String name;
    private Type type;
    private int maxHP;
    private int hp;
    private int speed;
    private int maxEnergy;
    private int currEnergy;
    private int energyRegen;
    private Attack[] attacks;

    public Pokemon(String id, String name, Type type, int maxHP, Attack[] attacks, int speed, int energy, int regen){
        this.id = id;
        this.name = name;
        this.type = type;
        this.maxHP = maxHP;
        this.hp = maxHP;
        this.attacks = attacks;
        this.speed = speed;
        this.maxEnergy = energy;
        this.currEnergy = energy;
        this.energyRegen = regen;
    }

    public Pokemon(Pokemon other){ // copy constructor
        this(
            other.getId(),
            other.getName(),
            other.getType(),
            other.getMaxHP(),
            other.getAttacks(),
            other.getSpeed(),
            other.getMaxEn(),
            other.getRegen()

        );
    }

    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public Type getType(){
        return type;
    }
    public int getMaxHP(){
        return maxHP;
    }
    public int getHp(){
        return hp;
    }
    public Attack[] getAttacks(){
        return attacks;
    }
    public int getMaxEn(){
        return maxEnergy;
    }

    public int getCurrEn(){
        return currEnergy;
    }
    
    public int getRegen(){
        return energyRegen;
    }

    public int getSpeed(){
        return speed;
    }

    public void setSpeed(int modifier){ //mod < 0 for slower , > for faster
        speed += modifier; 
    }

    public void setEn(int energyCost){ //negative cost for energy boost
        currEnergy -= energyCost;
    }

    public void regenEnergy(){
        if ((currEnergy + energyRegen) > maxEnergy){
            currEnergy = maxEnergy;
        } else {
            currEnergy += energyRegen;
        }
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

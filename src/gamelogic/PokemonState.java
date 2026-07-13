package gamelogic;

import model.Pokemon;

//*Helper fo Battlestate.java */
public class PokemonState {
    public String id;
    public String name;
    public String type;
    
    public int hp;
    public int maxHp;
    public int energy;
    public int maxEnergy;

    public boolean defeated;

    public PokemonState(Pokemon p){
        this.id = p.getId();
        this.name = p.getName();
        this.hp = p.getHp();
        this.maxHp = p.getMaxHP();
        this.energy = p.getCurrEn();
        this.maxEnergy = p.getMaxEn();
        this.type = p.getType().toString();
        this.defeated = p.isDefeated();
    }

    public PokemonState(PokemonState other){
        this.id = other.id;
        this.name = other.name;
        this.hp = other.hp;
        this.maxHp = other.maxHp;
        this.energy = other.energy;
        this.maxEnergy = other.maxEnergy;
        this.type = other.type;
        this.defeated = other.defeated;
    }
}

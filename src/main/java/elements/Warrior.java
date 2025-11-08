package elements;

import visitor.Action;

public class Warrior implements Character{
    private String name;
    private int health;
    private int strength;

    public Warrior(String name, int health, int strength) {
        this.name = name;
        this.health = health;
        this.strength = strength;
    }
    public String getName(){
        return name;
    }
    public int getHealth() {
        return health;
    }
    public int getStrength() {
        return strength;
    }

    @Override
    public void play(Action action) {
        action.apply(this);
    }
}

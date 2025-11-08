package elements;

import visitor.Action;

public class Archer implements Character{
    private String name;
    private int health;
    private int sharpshooting;

    public Archer(String name, int health, int sharpshooting){
        this.name = name;
        this.health = health;
        this.sharpshooting = sharpshooting;
    }
    public String getName() {
        return name;
    }
    public int getHealth() {
        return health;
    }

    public int getSharpshooting() {
        return sharpshooting;
    }

    @Override
    public void play(Action action) {
        action.apply(this);
    }
}

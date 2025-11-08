package elements;

import visitor.Action;

public class Mage implements Character{
    private String name;
    private int health;
    private int mana;

    public Mage(String name, int health, int mana) {
        this.name = name;
        this.health = health;
        this.mana = mana;
    }
    public String getName() {
        return name;
    }
    public int getHealth() {
        return health;
    }
    public int getMana() {
        return mana;
    }

    @Override
    public void play(Action action) {
        action.apply(this);
    }
}

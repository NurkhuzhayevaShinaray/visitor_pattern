package visitor;

import elements.Archer;
import elements.Mage;
import elements.Warrior;

public class Damage implements Action{
    @Override
    public void apply(Warrior warrior) {
        int damage = warrior.getStrength()- 15;
        System.out.println(warrior.getName()+ " damages " + damage+ "% "+" with punch");
    }
    @Override
    public void apply(Mage mage) {
        int damage = mage.getMana() - 25;
        System.out.println(mage.getName()+ " damages "+ damage+ "% "+" casting the spell");

    }
    @Override
    public void apply(Archer archer) {
        int damage = archer.getSharpshooting() - 10;
        System.out.println(archer.getName()+ " damages "+ damage+ "% "+ " multi-shooting arrows");
    }
}

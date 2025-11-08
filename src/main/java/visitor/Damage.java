package visitor;

import elements.Archer;
import elements.Mage;
import elements.Warrior;

public class Damage implements Action{
    @Override
    public void apply(Warrior warrior) {
        int damage = warrior.getStrength()- 15;
        System.out.println(warrior.getName()+ " damages " + damage+ "% of opponent's health "+" ,with punch");
    }
    @Override
    public void apply(Mage mage) {
        int damage = mage.getMana() - 25;
        System.out.println(mage.getName()+ " damages "+ damage+ "% of the opponent's health "+",casting the spell");

    }
    @Override
    public void apply(Archer archer) {
        int damage = archer.getSharpshooting() - 10;
        System.out.println(archer.getName()+ " damages "+ damage+ "% of the opponent's health"+ " ,multi-shooting arrows");
    }
}

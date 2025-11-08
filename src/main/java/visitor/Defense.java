package visitor;

import elements.Archer;
import elements.Mage;
import elements.Warrior;

public class Defense implements Action{
    @Override
    public void apply(Warrior warrior) {
        int blocking = warrior.getStrength() / 3;
        System.out.println(warrior.getName() + " defensing by blocking "+ blocking+"% of the attack" );
    }
    @Override
    public void apply(Mage mage) {
        int blocking = mage.getMana()/ 2;
        System.out.println(mage.getName() + " defensing by blocking "+ blocking+ "% of the attack");
    }
    @Override
    public void apply(Archer archer) {
        int blocking = archer.getSharpshooting()/ 5;
        System.out.println(archer.getName() + " defensing by blocking "+ blocking +"% of the attack");
    }
}

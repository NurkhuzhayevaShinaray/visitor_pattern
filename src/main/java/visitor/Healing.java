package visitor;

import elements.Archer;
import elements.Mage;
import elements.Warrior;

public class Healing implements Action{
    @Override
    public void apply(Warrior warrior) {
        if (warrior.getHealth()<= 50){
        int healing = warrior.getStrength() / 5;
        int newHealth = warrior.getHealth()+ healing;
        System.out.println(warrior.getName() + "'s health only half left, needs to heal: "+ healing+" = " + newHealth);
        } else {
            System.out.println(warrior.getName()+ " don't need healing");
        }
    }
    @Override
    public void apply(Mage mage) {
        if (mage.getHealth()<= 45){
            int healing = mage.getMana() / 7;
            int newHealth = mage.getHealth()+ healing;
            System.out.println(mage.getName() + "'s health only half left, needs to heal: "+ healing+" = " + newHealth);
        } else {
            System.out.println(mage.getName() +" don't need to heal");
        }
    }
    @Override
    public void apply(Archer archer) {
        if (archer.getHealth()<= 40){
            int healing = archer.getSharpshooting() / 3;
            int newHealth = archer.getHealth()+ healing;
            System.out.println(archer.getName() + "'s health only half left, needs to heal: "+ healing+" = " + newHealth);
    } else {
            System.out.println(archer.getName()+" don't need healing");
        }
    }
}

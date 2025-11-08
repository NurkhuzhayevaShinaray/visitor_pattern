import elements.Archer;
import elements.Character;
import elements.Mage;
import elements.Warrior;
import visitor.Action;
import visitor.Damage;
import visitor.Defense;
import visitor.Healing;

public class Main {
    public static void main(String[] args) {
        Action damageAction = new Damage();
        Action defenseAction = new Defense();
        Action healingAction = new Healing();

        Character warrior = new Warrior("Thor", 100, 95);
        Character mage = new Mage("Gandalf", 40, 70);
        Character archer = new Archer("Legolas", 75, 65);

        warrior.play(damageAction);
        mage.play(damageAction);
        archer.play(damageAction);

        warrior.play(defenseAction);
        mage.play(defenseAction);
        archer.play(defenseAction);

        warrior.play(healingAction);
        mage.play(healingAction);
        archer.play(healingAction);
    }
}
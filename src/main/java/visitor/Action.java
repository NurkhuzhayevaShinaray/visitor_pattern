package visitor;
import elements.Archer;
import elements.Mage;
import elements.Warrior;

public interface Action {
    void apply(Warrior warrior);
    void apply(Mage mage);
    void apply(Archer archer);

}

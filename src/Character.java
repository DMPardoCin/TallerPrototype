import java.util.ArrayList;
import java.util.List;

public abstract class Character implements Cloneable {

    protected String name;
    protected String characterClass;
    protected int level;
    protected int healthPoints;
    protected int energyPoints;
    protected List<String> abilities;

    public Character(String name, String characterClass) {
        this.name = name;
        this.characterClass = characterClass;
        this.level = 1;
        this.healthPoints = 100;
        this.energyPoints = 50;
        this.abilities = new ArrayList<>();
    }

    @Override
    public Character clone() {
        try {
            Character cloned = (Character) super.clone();
            cloned.abilities = new ArrayList<>(this.abilities);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error al clonar personaje", e);
        }
    }

    // Setters para personalizar el clon
    public void setName(String name)               { this.name = name; }
    public void setLevel(int level)                { this.level = level; }
    public void setHealthPoints(int healthPoints)  { this.healthPoints = healthPoints; }
    public void setEnergyPoints(int energyPoints)  { this.energyPoints = energyPoints; }
    public void addAbility(String ability)         { this.abilities.add(ability); }

    public abstract void display();
}

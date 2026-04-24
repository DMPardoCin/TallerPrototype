
public class Mago extends Character {

    public Mago(String name) {
        super(name, "Mago");
    
        this.healthPoints = 100;
        this.energyPoints = 200;
        this.abilities.add("Bola de Fuego");
        this.abilities.add("Teletransportacion");
    }

    @Override
    public void display() {
        System.out.println("=== " + characterClass + " ===");
        System.out.println("  Nombre      : " + name);
        System.out.println("  Nivel       : " + level);
        System.out.println("  Vida        : " + healthPoints);
        System.out.println("  Energia     : " + energyPoints);
        System.out.println("  Habilidades : " + abilities);
        System.out.println("==============================");
    }
}

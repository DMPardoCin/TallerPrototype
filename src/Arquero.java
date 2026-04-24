
public class Arquero extends Character {

    public Arquero(String name) {
        super(name, "Arquero");
        // Atributos base del Arquero
        this.healthPoints = 150;
        this.energyPoints = 120;
        this.abilities.add("Disparo Certero");
        this.abilities.add("Lluvia de Flechas");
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

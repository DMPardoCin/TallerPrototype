
public class Guerrero extends Character {

    public Guerrero(String name) {
        super(name, "Guerrero");
       
        this.healthPoints = 200;
        this.energyPoints = 80;
        this.abilities.add("Golpe Brutal");
        this.abilities.add("Escudo de Acero");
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


import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

       
        List<Character> sinPrototype = new ArrayList<>();

        long start1 = System.currentTimeMillis();
        for (int i = 0; i < 100_000; i++) {
            sinPrototype.add(CharacterFactory.createGuerrero("Guerrero_" + i));
        }
        long end1 = System.currentTimeMillis();

        System.out.println("=== SIN PATRON PROTOTYPE ===");
        System.out.println("Characters created : " + sinPrototype.size());
        System.out.println("Time               : " + (end1 - start1) + " ms");

        
        PrototypeRegistry registry = new PrototypeRegistry();
        List<Character> conPrototype = new ArrayList<>();

        long start2 = System.currentTimeMillis();
        for (int i = 0; i < 100_000; i++) {
            Character clon = registry.getPrototype("guerrero");
            clon.setName("Guerrero_" + i);
            conPrototype.add(clon);
        }
        long end2 = System.currentTimeMillis();

        System.out.println("\n=== CON PATRON PROTOTYPE ===");
        System.out.println("Characters created : " + conPrototype.size());
        System.out.println("Time               : " + (end2 - start2) + " ms");

        System.out.println("\n=== DEMO: CLONES PERSONALIZADOS ===");

        Character guerrero = registry.getPrototype("guerrero");
        guerrero.setName("Thor");
        guerrero.setLevel(15);
        guerrero.setHealthPoints(350);
        guerrero.display();

        Character mago = registry.getPrototype("mago");
        mago.setName("Gandalf");
        mago.setLevel(30);
        mago.setEnergyPoints(500);
        mago.addAbility("Invocacion Arcana");
        mago.display();

        Character arquero = registry.getPrototype("arquero");
        arquero.setName("Legolas");
        arquero.setLevel(20);
        arquero.setHealthPoints(180);
        arquero.display();

        System.out.println("=== PROTOTIPOS BASE INTACTOS ===");
        registry.getPrototype("guerrero").display();
        registry.getPrototype("mago").display();
        registry.getPrototype("arquero").display();
    }
}

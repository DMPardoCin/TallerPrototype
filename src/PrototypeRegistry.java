
import java.util.HashMap;
import java.util.Map;

public class PrototypeRegistry {

    private final Map<String, Character> prototypes = new HashMap<>();

    public PrototypeRegistry() {
  
        prototypes.put("guerrero", new Guerrero("Guerrero Base"));
        prototypes.put("mago",     new Mago("Mago Base"));
        prototypes.put("arquero",  new Arquero("Arquero Base"));
    }

  
    public Character getPrototype(String type) {
        Character prototype = prototypes.get(type.toLowerCase());
        if (prototype == null) {
            throw new IllegalArgumentException("Prototipo no registrado: " + type);
        }
        return prototype.clone();
    }

    // Permite registrar prototipos adicionales en tiempo de ejecucion
    public void register(String key, Character character) {
        prototypes.put(key, character);
    }
}

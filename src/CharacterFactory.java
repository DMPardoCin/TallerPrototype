
public class CharacterFactory {

   
    public static Guerrero createGuerrero(String name) {
        Guerrero guerrero = new Guerrero(name);
        guerrero.level = 1;
        guerrero.healthPoints = 200;
        guerrero.energyPoints = 80;
        return guerrero;
    }

    public static Mago createMago(String name) {
        Mago mago = new Mago(name);
        mago.level = 1;
        mago.healthPoints = 100;
        mago.energyPoints = 200;
        return mago;
    }

    public static Arquero createArquero(String name) {
        Arquero arquero = new Arquero(name);
        arquero.level = 1;
        arquero.healthPoints = 150;
        arquero.energyPoints = 120;
        return arquero;
    }
}

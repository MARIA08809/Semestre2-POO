public class Arma {
    public static final Arma[] ARMAS = {
        new Arma("Espada Solar", 8),
        new Arma("Hacha del Trueno", 10),
        new Arma("Lanza Sagrada", 6),
        new Arma("Baston Arcano", 6),
        new Arma("Grimorio Prohibido", 10),
        new Arma("Orbe de Cristal", 8),
        new Arma("Garras de Obsidiana", 7),
        new Arma("Cola de Fuego", 9),
        new Arma("Colmillos Helados", 8)
    };

    private String nombre;
    private int dano;

    public Arma(String nombre, int dano) {
        this.nombre = nombre;
        this.dano = dano;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDano() {
        return dano;
    }
}
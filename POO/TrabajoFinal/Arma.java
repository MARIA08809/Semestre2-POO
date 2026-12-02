package TrabajoFinal;

public class Arma {
    public static final Arma[] ARMAS = {
        new Arma("Espada de luz", 8),
        new Arma("Baston arcano", 6),
        new Arma("Garras de fuego", 9),
        new Arma("Hacha de trueno", 10),
        new Arma("Arco de hielo", 7),
        new Arma("Daga sombria", 5)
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

    @Override
    public String toString() {
        return nombre + " (+" + dano + " de dano)";
    }
}
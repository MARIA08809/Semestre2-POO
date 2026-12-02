package TrabajoFinal;

import java.util.Random;

public class Personaje {
    protected static final Random RAND = new Random();
    protected static final int MAX_DANO = 30;
    protected static final int MIN_DANO = 10;

    private String nombre;
    private int puntosDeVida;
    private Arma[] arma;

    public Personaje(String nombre, int puntosDeVida, Arma[] arma) {
        this.nombre = nombre;
        this.puntosDeVida = puntosDeVida;
        this.arma = arma;
    }

    protected int calcularDano() {
        Random rand = new Random();
        return rand.nextInt((MAX_DANO - MIN_DANO) + 1) + MIN_DANO;
    }

    protected int probEsquivar() {
        return 0;
    }

    public boolean esquivar() {
        if (RAND.nextInt(100) < probEsquivar()) {
            System.out.println("   -> " + nombre + " " + mensajeEsquiva() + ".");
            return true;
        }
        return false;
    }

    protected String mensajeEsquiva() {
        return "esquiva el ataque";
    }

    public void atacar(Personaje oponente) {
        int dano = calcularDano();
        System.out.println(nombre + " ataca a " + oponente.getNombre()
                + " con " + arma[0].getNombre() + ".");

        if (oponente.esquivar()) {
            System.out.println("   -> ¡" + oponente.getNombre() + " esquiva el ataque!");
            return;
        }

        int antes = oponente.getPuntosDeVida();
        oponente.recibirDano(dano);
        int real = antes - oponente.getPuntosDeVida();
        System.out.println("   -> causa " + real + " puntos de dano.");
    }

    public void recibirDano(int dano) {
        this.puntosDeVida -= dano;
        if (this.puntosDeVida < 0) {
            this.puntosDeVida = 0;
        }
    }

    public boolean estaVivo() {
        return this.puntosDeVida > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntosDeVida() {
        return puntosDeVida;
    }

    public Arma[] getArma() {
        return arma;
    }

    public String getTipo() {
        return "Personaje";
    }
}

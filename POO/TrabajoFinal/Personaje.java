import java.util.Random;

public class Personaje {
    private String nombre;
    protected int puntosDeVida;
    protected Arma[] arma;                
    protected Random rand = new Random();
    protected final int MAX_DANO = 30;
    protected final int MIN_DANO = 10;

    public Personaje(String nombre, int puntosDeVida, Arma[] arma) {
        this.nombre = nombre;
        this.puntosDeVida = puntosDeVida;
        this.arma = arma;
    }

 // Dano = base aleatoria (10 a 20) + dano del arma (hasta 10) => siempre entre 10 y 30
    public void atacar(Personaje oponente) {
        Arma armaUsada = arma[rand.nextInt(arma.length)];
        int dano = rand.nextInt((MAX_DANO - MIN_DANO - 10) + 1) + MIN_DANO + armaUsada.getDano();

        System.out.println(this.nombre + " ataca a " + oponente.getNombre() + " con " + armaUsada.getNombre() + ".");
        int antes = oponente.getPuntosDeVida();
        oponente.recibirDano(dano);
        int real = antes - oponente.getPuntosDeVida();
        System.out.println("   -> " + oponente.getNombre() + " recibe " + real + " puntos de dano.");
    }

    public void recibirDano(int dano) {
        this.puntosDeVida -= dano;
        if (this.puntosDeVida < 0) {
            this.puntosDeVida = 0; 
        }
    }

    public void setPuntosDeVida(int puntosDeVida) {
        this.puntosDeVida = puntosDeVida;
    }
    public boolean estaVivo() {
        return this.puntosDeVida > 0;
    }

    public Arma[] getArma() {
        return this.arma;
    }
    public String getNombre() {
        return this.nombre;
    }
    
    public int getPuntosDeVida() {
        return this.puntosDeVida;
    }
}
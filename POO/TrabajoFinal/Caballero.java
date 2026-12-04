// Caballero: mucha vida y defensa. Puede SALTAR para dar un golpe aplastante.
// Cualidad especial: VALOR. Cada golpe que recibe aumenta su valor en 1 (maximo 10),
// y el valor se suma al dano de sus ataques. Mientras mas lo golpean, mas fuerte pega.
public class Caballero extends Personaje {
    private int defensa = 5;
    private int valor = 0;
    private final int MAX_VALOR = 10;

    public Caballero(String nombre, Arma[] arma) {
        super(nombre, 120, arma);
    }

    @Override
    public void atacar(Personaje oponente) {
        Arma armaUsada = arma[rand.nextInt(arma.length)];
        int dano = rand.nextInt((MAX_DANO - MIN_DANO - 10) + 1) + MIN_DANO + armaUsada.getDano();

        System.out.println(getNombre() + " (Caballero) ataca a " + oponente.getNombre() + " con " + armaUsada.getNombre() + ".");
        if (valor > 0) {
            System.out.println(getNombre() + " se crece ante el dolor: su VALOR le da +" + valor + " de dano.");
            dano += valor;
        }
        if (rand.nextInt(100) < 25) { // 25% de probabilidad de salto
            System.out.println(getNombre() + " salta por los aires y cae con un golpe aplastante! (+5)");
            dano += 5;
        }
        dano = Math.min(MAX_DANO, dano);

        int antes = oponente.getPuntosDeVida();
        oponente.recibirDano(dano);
        int real = antes - oponente.getPuntosDeVida();
        System.out.println("   -> " + oponente.getNombre() + " recibe " + real + " puntos de dano.");
    }

    // La armadura reduce el dano recibido y cada golpe aumenta el valor
    @Override
    public void recibirDano(int dano) {
        super.recibirDano(Math.max(0, dano - defensa));
        if (valor < MAX_VALOR) {
            valor++;
        }
    }
}
// Hechicero: poca vida pero poder magico. Gasta mana para lanzar hechizos potentes.
// Cualidad especial: SABIDURIA. Cuando ataca sin hechizo, medita y recupera
// tanto mana como puntos de sabiduria tenga.
public class Hechicero extends Personaje {
    private int mana = 60;
    private int sabiduria = 10;
    private final int COSTO_HECHIZO = 20;

    public Hechicero(String nombre, Arma[] arma) {
        super(nombre, 80, arma);
    }

    @Override
    public void atacar(Personaje oponente) {
        Arma armaUsada = arma[rand.nextInt(arma.length)];
        int dano = rand.nextInt((MAX_DANO - MIN_DANO - 10) + 1) + MIN_DANO + armaUsada.getDano();

        System.out.println(getNombre() + " (Hechicero) ataca a " + oponente.getNombre() + " con " + armaUsada.getNombre() + ".");
        if (mana >= COSTO_HECHIZO) {
            mana -= COSTO_HECHIZO;
            System.out.println(getNombre() + " lanza un HECHIZO! (+10) Mana restante: " + mana);
            dano += 10;
        } else {
            mana += sabiduria;
            System.out.println(getNombre() + " ataca sin magia y medita: su SABIDURIA le devuelve " + sabiduria + " de mana. Mana: " + mana);
        }
        dano = Math.min(MAX_DANO, dano);

        int antes = oponente.getPuntosDeVida();
        oponente.recibirDano(dano);
        int real = antes - oponente.getPuntosDeVida();
        System.out.println("   -> " + oponente.getNombre() + " recibe " + real + " puntos de dano.");
    }
}
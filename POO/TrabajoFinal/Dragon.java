// Dragon: criatura voladora. Puede ESQUIVAR volando y cada 3 ataques lanza ALIENTO DE FUEGO.
// Cualidad especial: ESCAMAS DORADAS. Tiene 3 escamas; cada golpe que no esquiva rompe
// una escama, que absorbe 5 puntos de dano. Sin escamas, recibe el golpe completo.
public class Dragon extends Personaje {
    private int escamas = 3;
    private int contadorAtaques = 0;

    public Dragon(String nombre, Arma[] arma) {
        super(nombre, 100, arma);
    }

    @Override
    public void atacar(Personaje oponente) {
        contadorAtaques++;
        Arma armaUsada = arma[rand.nextInt(arma.length)];
        int dano = rand.nextInt((MAX_DANO - MIN_DANO - 10) + 1) + MIN_DANO + armaUsada.getDano();

        System.out.println(getNombre() + " (Dragon) ataca a " + oponente.getNombre() + " con " + armaUsada.getNombre() + ".");
        if (contadorAtaques % 3 == 0) {
            System.out.println(getNombre() + " respira y lanza su ALIENTO DE FUEGO! (+8)");
            dano += 8;
        }
        dano = Math.min(MAX_DANO, dano);

        int antes = oponente.getPuntosDeVida();
        oponente.recibirDano(dano);
        int real = antes - oponente.getPuntosDeVida();
        System.out.println("   -> " + oponente.getNombre() + " recibe " + real + " puntos de dano.");
    }

    // Al volar tiene 30% de probabilidad de esquivar; si no, una escama absorbe parte del dano
    @Override
    public void recibirDano(int dano) {
        if (rand.nextInt(100) < 30) {
            System.out.println("   (" + getNombre() + " alza el vuelo y esquiva el ataque!)");
            return;
        }
        if (escamas > 0) {
            escamas--;
            System.out.println("   (una ESCAMA DORADA de " + getNombre() + " se rompe y absorbe 5 de dano. Escamas: " + escamas + ")");
            dano = Math.max(0, dano - 5);
        }
        super.recibirDano(dano);
    }
}
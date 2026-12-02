package TrabajoFinal;

public class Mago extends Personaje {
    public Mago(String nombre, Arma[] armas) {
        super(nombre, 90, armas);
    }

    @Override
    public String getTipo() {
        return "Mago";
    }

    @Override
    protected int calcularDano() {
        int dano = super.calcularDano();
        if (RAND.nextInt(100) < 30) {
            System.out.println("   El Mago lanza un hechizo poderoso!");
            dano += 7;
        }
        return Math.min(MAX_DANO, dano);
    }

    @Override
    protected int probEsquivar() {
        return 20;
    }

    @Override
    protected String mensajeEsquiva() {
        return "se teletransporta y esquiva el ataque";
    }
}
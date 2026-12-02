package TrabajoFinal;

public class Dragon extends Personaje {
    public Dragon(String nombre, Arma[] armas) {
        super(nombre, 100, armas);
    }

    @Override
    public String getTipo() {
        return "Dragon";
    }

    @Override
    protected int calcularDano() {
        int dano = super.calcularDano();
        if (RAND.nextInt(100) < 20) {
            System.out.println("   Aliento de fuego del Dragon!");
            dano += 8;
        }
        return Math.min(MAX_DANO, dano);
    }

    @Override
    protected int probEsquivar() {
        return 25;
    }

    @Override
    protected String mensajeEsquiva() {
        return "vuela y esquiva el ataque";
    }
}
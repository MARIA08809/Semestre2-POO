package TrabajoFinal;

public class Caballero extends Personaje {
    public Caballero(String nombre, Arma[] armas) {
        super(nombre, 120, armas);
    }

    @Override
    public String getTipo() {
        return "Caballero";
    }

    @Override
    protected int probEsquivar() {
        return 15;
    }

    @Override
    protected String mensajeEsquiva() {
        return "bloquea el ataque con su escudo";
    }
}
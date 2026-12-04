import java.util.Scanner;

public class Main {

    // Arreglos de personajes y su descripcion (misma posicion en ambos)
    private static final String[] PERSONAJES = { "Caballero", "Dragon", "Hechicero" };
    private static final String[] DESCRIPCIONES = {
        "Vida 120, defensa 5, salta. Cualidad: VALOR",
        "Vida 100, vuela y esquiva. Cualidad: ESCAMAS",
        "Vida 80, lanza hechizos. Cualidad: SABIDURIA"
    };

    // Devuelve la posicion del texto en la lista (o 0 si no existe)
    private static int buscar(String texto, String[] lista) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i].equalsIgnoreCase(texto.trim())) {
                return i;
            }
        }
        System.out.println("   (dato no valido, se usa " + lista[0] + ")");
        return 0;
    }

    // Lee los datos del jugador igual que en el PDF: con Scanner y nextLine()
    private static Personaje crearJugador(Scanner scanner, int numero, String[] nombresArmas) {
        System.out.print("Introduce el nombre del jugador " + numero + ": ");
        String nombre = scanner.nextLine();

        System.out.print("Introduce el personaje del jugador " + numero + ": ");
        int tipo = buscar(scanner.nextLine(), PERSONAJES);

        System.out.print("Introduce el arma del jugador " + numero + ": ");
        Arma[] arma = { Arma.ARMAS[buscar(scanner.nextLine(), nombresArmas)] };

        if (tipo == 0) {
            return new Caballero(nombre, arma);
        } else if (tipo == 1) {
            return new Dragon(nombre, arma);
        }
        return new Hechicero(nombre, arma);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Se muestran los arreglos de personajes y de armas
        System.out.println("Personajes:");
        for (int i = 0; i < PERSONAJES.length; i++) {
            System.out.println("  - " + PERSONAJES[i] + ": " + DESCRIPCIONES[i]);
        }
        System.out.println("Armas:");
        String[] nombresArmas = new String[Arma.ARMAS.length];
        for (int i = 0; i < Arma.ARMAS.length; i++) {
            nombresArmas[i] = Arma.ARMAS[i].getNombre();
            System.out.println("  - " + nombresArmas[i] + " (+" + Arma.ARMAS[i].getDano() + ")");
        }
        System.out.println();

        Personaje p1 = crearJugador(scanner, 1, nombresArmas);
        Personaje p2 = crearJugador(scanner, 2, nombresArmas);

        Arcanum juego = new Arcanum(p1, p2);
        juego.iniciarPelea();
        scanner.close();
    }
}
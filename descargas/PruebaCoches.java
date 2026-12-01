/**
 * Demuestra la creación y utilización de objetos Coche mediante
 * una animación sencilla en la consola.
 */
public class PruebaCoches {
    private static final int ANCHO_PISTA = 60;
    private static final int PAUSA_MS = 150;

    /**
     * Crea tres coches y simula la conducción del primero.
     * @param args argumentos de línea de comandos
     * @throws InterruptedException si se interrumpe la espera
     */
    public static void main(String[] args) throws InterruptedException {
        Coche coche1 = new Coche("5671BCD", "Ford", "Focus", "rojo", 130);
        Coche coche2 = new Coche("4410KLM", "Seat", "Ibiza", "azul", 95);
        Coche coche3 = new Coche("8820HTX", "Renault", "Clio", "blanco", 90);
        double posicion = 0;

        coche1.ponerEnMarcha();
        // Cada fotograma consulta la velocidad real del objeto.
        for (int i = 0; i < 6; i++) {
            coche1.acelerar(10);
            posicion = animar(coche1, posicion, "Acelerando");
        }
        posicion = animar(coche1, posicion, "Velocidad constante");
        for (int i = 0; i < 6; i++) {
            coche1.frenar(10);
            posicion = animar(coche1, posicion, "Frenando");
        }
        coche1.parar();
        dibujar(coche1, (int) posicion, "Motor apagado");

        // Los otros objetos conservan su estado inicial.
        System.out.println(coche1);
        System.out.println(coche2);
        System.out.println(coche3);
        System.out.println("Coches creados: " + Coche.getTotalCoches());
    }

    /**
     * Representa varios fotogramas a la velocidad actual del coche.
     * @param coche objeto que se representa
     * @param posicion posición inicial en la pista
     * @param fase descripción de la operación
     * @return posición final en la pista
     * @throws InterruptedException si se interrumpe la espera
     */
    private static double animar(Coche coche, double posicion, String fase)
            throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            // Escala visual: no representa una distancia física real.
            posicion = (posicion + coche.getVelocidad() / 20.0) % ANCHO_PISTA;
            dibujar(coche, (int) posicion, fase);
            Thread.sleep(PAUSA_MS);
        }
        return posicion;
    }

    /**
     * Dibuja un fotograma mediante caracteres ASCII y secuencias ANSI.
     * @param coche objeto cuyo estado se consulta
     * @param posicion número de espacios antes del dibujo
     * @param fase descripción de la operación
     */
    private static void dibujar(Coche coche, int posicion, String fase) {
        // Limpiamos la consola y situamos el cursor al principio.
        System.out.print("\033[2J\033[H");
        String margen = " ".repeat(posicion);
        System.out.println(fase + " | Velocidad: " + coche.getVelocidad() + " km/h");
        System.out.println();
        System.out.println(margen + "    ______");
        System.out.println(margen + " __/|_||_\\`.__");
        System.out.println(margen + "(   _    _   _\\");
        System.out.println(margen + "=`-(_)--(_)-'");
        System.out.println("=".repeat(ANCHO_PISTA + 16));
        System.out.flush();
    }
}

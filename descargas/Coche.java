/**
 * Representa un coche mediante sus características y su estado.
 * Permite simular operaciones de conducción y consultar sus datos.
 * También registra el número de objetos creados de esta clase.
 */
public class Coche {

    // Constantes y atributos de clase
    /**
     * Número de ruedas común a todos los coches del modelo.
     */
    private static final int NUMERO_RUEDAS = 4;
    /**
     * Contador compartido de coches creados.
     */
    private static int totalCoches = 0;

    // Atributos de instancia
    /**
     * Matrícula del vehículo, no reasignable tras su inicialización.
     */
    private final String matricula;
    /**
     * Marca del vehículo.
     */
    private String marca;
    /**
     * Modelo del vehículo.
     */
    private String modelo;
    /**
     * Color del vehículo.
     */
    private String color;
    /**
     * Potencia del motor en caballos de vapor (CV).
     */
    private int potencia;
    /**
     * Velocidad actual en kilómetros por hora (km/h).
     */
    private int velocidad;
    /**
     * Indica si el motor está en marcha.
     */
    private boolean enMarcha;

    // Constructores
    /**
     * Inicializa un coche parado y con el motor apagado.
     *
     * @param matricula matrícula del vehículo
     * @param marca marca del vehículo
     * @param modelo modelo del vehículo
     * @param color color inicial del vehículo
     * @param potencia potencia del motor en CV
     */
    public Coche(String matricula, String marca, String modelo,
                 String color, int potencia) {
        // this distingue los atributos de los parámetros del constructor.
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.potencia = potencia;
        // Estado inicial: coche parado y motor apagado.
        this.velocidad = 0;
        this.enMarcha = false;
        // Actualizamos el contador compartido por todos los objetos.
        totalCoches++;
    }

    /**
     * Inicializa un coche de color blanco.
     *
     * @param matricula matrícula del vehículo
     * @param marca marca del vehículo
     * @param modelo modelo del vehículo
     * @param potencia potencia del motor en CV
     */
    public Coche(String matricula, String marca, String modelo, int potencia) {
        // Delegamos en el otro constructor para reutilizar la inicialización.
        this(matricula, marca, modelo, "blanco", potencia);
    }

    // Métodos de comportamiento
    /**
     * Arranca el motor del coche.
     */
    public void ponerEnMarcha() {
        enMarcha = true;
    }

    /**
     * Detiene el coche y apaga el motor.
     */
    public void parar() {
        velocidad = 0;
        enMarcha = false;
    }

    /**
     * Aumenta la velocidad si el motor está en marcha y el incremento
     * es positivo y no provoca un desbordamiento de tipo {@code int}.
     * Si no se cumplen estas condiciones, conserva la velocidad actual.
     *
     * @param incremento incremento de velocidad en km/h
     */
    public void acelerar(int incremento) {
        // Comprobamos el estado del motor y evitamos incrementos no positivos
        // y desbordamientos del tipo int.
        if (enMarcha && incremento > 0
                && incremento <= Integer.MAX_VALUE - velocidad) {
            velocidad += incremento;
        }
    }

    /**
     * Reduce la velocidad sin permitir que sea negativa.
     * Si el decremento no es positivo, no modifica la velocidad.
     *
     * @param decremento reducción de velocidad en km/h
     */
    public void frenar(int decremento) {
        if (decremento > 0) {
            // Math.max impide que la velocidad resultante sea negativa.
            velocidad = Math.max(0, velocidad - decremento);
        }
    }

    /**
     * Detiene el coche sin modificar el estado del motor.
     */
    public void frenar() {
        velocidad = 0;
    }

    /**
     * Cambia el color del coche mediante el método {@link #setColor(String)}.
     *
     * @param color nuevo color del vehículo
     */
    public void pintar(String color) {
        setColor(color);
    }

    // Getters y setters
    /**
     * Consulta la matrícula del vehículo.
     *
     * @return la matrícula del vehículo
     */
    public String getMatricula() {
        return matricula;
    }

    /**
     * Consulta la marca del vehículo.
     *
     * @return la marca del vehículo
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Consulta el modelo del vehículo.
     *
     * @return el modelo del vehículo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Consulta el color del vehículo.
     *
     * @return el color del vehículo
     */
    public String getColor() {
        return color;
    }

    /**
     * Establece el color del vehículo.
     *
     * @param color nuevo color del vehículo
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * Consulta la potencia del motor en CV.
     *
     * @return la potencia del motor en CV
     */
    public int getPotencia() {
        return potencia;
    }

    /**
     * Consulta la velocidad actual en km/h.
     *
     * @return la velocidad actual en km/h
     */
    public int getVelocidad() {
        return velocidad;
    }

    /**
     * Consulta el estado del motor.
     *
     * @return {@code true} si el motor está en marcha; {@code false} en caso contrario
     */
    public boolean isEnMarcha() {
        return enMarcha;
    }

    // Métodos de clase
    /**
     * Consulta el contador de coches creados.
     *
     * @return número de coches creados
     */
    public static int getTotalCoches() {
        return totalCoches;
    }

    /**
     * Consulta el número de ruedas definido para este modelo.
     *
     * @return número de ruedas
     */
    public static int getNumeroRuedas() {
        return NUMERO_RUEDAS;
    }

    // Representación textual
    /**
     * Devuelve una representación textual de las características y el estado del coche.
     *
     * @return cadena con la información del vehículo
     */
    @Override
    public String toString() {
        return "Coche{" +
                "matricula=" + matricula +
                ", marca=" + marca +
                ", modelo=" + modelo +
                ", color=" + color +
                ", potencia=" + potencia + " CV" +
                ", velocidad=" + velocidad + " km/h" +
                ", enMarcha=" + enMarcha +
                "}";
    }
}

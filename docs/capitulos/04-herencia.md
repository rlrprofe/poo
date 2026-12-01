# 4. Herencia

En los capítulos anteriores hemos estudiado cómo definir clases, crear objetos y proteger su estado mediante la encapsulación. En este capítulo estudiaremos cómo organizar clases relacionadas en jerarquías y reutilizar sus características y comportamientos comunes.

## 4.1. Concepto de herencia

Imagina que nuestra empresa de alquiler incorpora camiones y motocicletas. Todos tienen matrícula, marca, velocidad y operaciones como acelerar y frenar. Si definimos cada clase de forma independiente, repetiremos código.

![Clases independientes con características comunes repetidas](../img/herencia-antes.svg)

Podemos extraer lo común a una clase `Vehiculo` y especializarla mediante otras clases.

![Jerarquía de vehículos con una superclase y tres subclases](../img/herencia-despues.svg)

La **herencia** es un mecanismo que permite definir una clase a partir de otra existente, reutilizando y especializando su estructura y comportamiento.

- **Superclase** (clase base): clase de la que deriva otra.
- **Subclase** (clase derivada): clase que amplía o especializa otra.

La organización resultante constituye una **jerarquía de clases**. La motocicleta aparece como ejemplo conceptual; el ejemplo Java se centra en `Coche` y `Camion`.

## 4.2. Generalización y especialización

La **generalización** identifica características comunes de clases específicas y las reúne en una clase más general. La **especialización** define clases más concretas a partir de una general.

La herencia expresa una relación **«es-un»** (*is-a*): un coche es un vehículo. Esta relación debe ser coherente también en el comportamiento: una subclase debe poder utilizarse donde se espera su superclase sin incumplir sus contratos.

Una subclase puede añadir miembros y sobrescribir métodos de instancia heredados cuando las reglas de Java lo permiten.

## 4.3. Implementación de la herencia en Java

La palabra reservada `extends` establece la relación de herencia.

```java
public class Coche extends Vehiculo {
    // Miembros específicos de Coche
}
```

Un objeto `Coche` contiene también el estado definido en `Vehiculo`. Sin embargo, los miembros privados no se heredan como miembros de la subclase y no pueden accederse directamente desde ella. Los métodos públicos heredados permiten consultar o modificar ese estado de forma controlada.

| Visibilidad | Acceso desde una subclase |
|---|---|
| `public` | Sí |
| `protected` | Sí, con restricciones fuera del paquete |
| Sin modificador | Si pertenece al mismo paquete |
| `private` | No directamente |

Fuera del paquete, el acceso protegido a miembros de instancia desde una subclase se realiza mediante `this`, `super` o una referencia cuyo tipo sea esa subclase o una derivada. Se recomienda conservar los atributos privados siempre que sea posible.

## 4.4. Constructores en una jerarquía de clases

Los constructores no se heredan. En Java 21, una llamada explícita a `super(...)` o `this(...)` debe ser la primera sentencia del constructor. `super(...)` invoca un constructor de la superclase directa.

```java
public Coche(String matricula, String marca, String modelo, String color,
             int potencia, int numPuertas) {
    super(matricula, marca, modelo, color, potencia);
    this.numPuertas = numPuertas;
}
```

Si no se escribe `super(...)` ni `this(...)`, el compilador introduce `super()`. Debe existir un constructor sin parámetros accesible en la superclase. Si se utiliza `this(...)`, la cadena de constructores acaba invocando un constructor de la superclase.

```mermaid
sequenceDiagram
    participant P as Programa
    participant C as Constructor Coche
    participant V as Constructor Vehiculo
    P->>C: new Coche(...)
    C->>V: super(...)
    V-->>C: Inicialización de Vehiculo
    C-->>P: Objeto inicializado
```

## 4.5. Sobrescritura de métodos

La **sobrescritura** (*overriding*) permite proporcionar una implementación específica de un método de instancia heredado. Debe conservarse la firma, el retorno debe ser compatible y no puede reducirse la visibilidad ni ampliarse las excepciones comprobadas declaradas. Los métodos estáticos se ocultan, no se sobrescriben.

```java
@Override
public int getVelocidadMaxima() {
    return 90;
}
```

`@Override` permite al compilador verificar que realmente se está sobrescribiendo un método. `super.toString()` permite invocar la implementación de la superclase.

| | Sobrecarga | Sobrescritura |
|---|---|---|
| Firma | Mismo nombre, parámetros distintos | Misma firma |
| Ubicación | Misma clase o métodos heredados | Subclase |
| Finalidad | Varias formas de invocación | Especializar el comportamiento |

La resolución de la llamada se realiza en compilación; para métodos de instancia sobrescritos, la implementación se selecciona en ejecución según el tipo real del objeto. Lo estudiaremos en [polimorfismo](05-polimorfismo.md).

## 4.6. Tipos de herencia

- **Simple:** cada clase tiene una única superclase directa.
- **Multinivel:** una clase deriva de otra que a su vez deriva de una tercera.
- **Jerárquica:** varias subclases comparten una superclase.
- **Múltiple:** una clase deriva directamente de varias superclases.

```mermaid
classDiagram
    Vehiculo <|-- Coche
    Vehiculo <|-- Camion
    Camion <|-- CamionRefrigerado
```

Java admite herencia simple entre clases, incluidas las jerarquías multinivel y ramificadas. La herencia múltiple de clases no está permitida. Una clase puede implementar varias interfaces, como veremos en el capítulo siguiente.

## 4.7. La clase Object

`Object` es la raíz de la jerarquía de clases Java. Una clase sin `extends` explícito deriva de `Object` (excepto la propia clase `Object`).

### toString()

Devuelve una representación textual del objeto. Se puede sobrescribir para mostrar información útil, como ya hicimos en `Coche`.

### equals() y hashCode()

`==` compara referencias cuando los operandos son objetos. La implementación de `Object.equals()` también compara identidad; podemos sobrescribirla para definir una igualdad lógica.

Por ejemplo, dos objetos que representan el mismo vehículo podrían considerarse iguales si tienen la misma matrícula. Esta es una decisión del modelo, no una regla automática de Java. En este ejemplo opcional se exige que ambos objetos tengan el mismo tipo concreto.

```java
// Métodos opcionales dentro de Vehiculo
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Vehiculo otro = (Vehiculo) obj;
    return java.util.Objects.equals(matricula, otro.matricula);
}

@Override
public int hashCode() {
    return java.util.Objects.hash(matricula);
}
```

La conversión `(Vehiculo) obj` se estudiará con más detalle en polimorfismo. `equals()` debe ser reflexivo, simétrico, transitivo y consistente, y devolver `false` ante `null`. Si dos objetos son iguales según `equals()`, deben tener el mismo `hashCode()`; el recíproco no es obligatorio. Es recomendable utilizar atributos estables para calcular ambos métodos. Este contrato será importante al estudiar colecciones como `HashSet` y `HashMap`.

## 4.8. Restricciones de la herencia

Una clase `final` no admite subclases. Un método de instancia `final` no puede sobrescribirse.

## 4.9. Ventajas y consideraciones de diseño


**Ventajas**

- **Reutilización del software:** se escribe una vez y se aprovecha en todas las subclases.
- **Mantenimiento:** reducir duplicidades puede facilitar las correcciones y pruebas.
- **Consistencia de la interfaz:** las subclases pueden compartir operaciones y contratos.
- **Prototipado rápido:** se parte de clases existentes.

**Precauciones**

!!! warning "Herencia no es «copiar código»"
    Hereda solo cuando se cumpla la relación **«es-un»**. Una clase `Coche` **no** hereda de `Motor`: un coche **tiene un** motor. Heredar para reutilizar código cuando no hay una relación «es-un» crea jerarquías confusas y frágiles. Esa relación «tiene-un» se modela con **asociación, agregación o composición**, que veremos en el [capítulo 6](06-relaciones.md).


## 4.10. Representación de la herencia en UML

La herencia (**generalización**) se dibuja con una **flecha de línea continua y punta triangular hueca** que va de la subclase a la superclase.

```mermaid
classDiagram
    class Vehiculo {
        -String matricula
        -String marca
        -int velocidad
        +acelerar(int incremento) void
        +getVelocidadMaxima() int
    }
    class Coche {
        -int numPuertas
        +getVelocidadMaxima() int
    }
    class Camion {
        -double cargaMaxima
        +getVelocidadMaxima() int
    }
    Vehiculo <|-- Coche
    Vehiculo <|-- Camion
```

En el diagrama solo aparecen los elementos **propios** de cada clase; lo heredado no se repite. `Camion` vuelve a mostrar `getVelocidadMaxima()` porque lo **redefine**.


## 4.11. Ejemplo completo: jerarquía de vehículos

El coche conserva el límite de 220 km/h del capítulo anterior. El camión utiliza 90 km/h como límite del modelo didáctico, no como afirmación universal sobre límites legales. La clase base ofrece un valor por defecto de 180 km/h.

### Vehiculo.java

```java
// Vehiculo.java
public class Vehiculo {

    private final String matricula;
    private String marca;
    private String modelo;
    private String color;
    private int potencia;
    private int velocidad;
    private boolean enMarcha;

    public Vehiculo(String matricula, String marca, String modelo, String color, int potencia) {
        if (potencia <= 0) {
            throw new IllegalArgumentException("La potencia debe ser positiva");
        }
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.potencia = potencia;
    }

    public void ponerEnMarcha() {
        enMarcha = true;
    }

    public void parar() {
        velocidad = 0;
        enMarcha = false;
    }

    public void acelerar(int incremento) {
        if (incremento <= 0) {
            throw new IllegalArgumentException("El incremento debe ser positivo");
        }
        if (!enMarcha) {
            throw new IllegalStateException("El vehículo está parado: hay que ponerlo en marcha");
        }
        velocidad = (int) Math.min((long) velocidad + incremento, getVelocidadMaxima());
    }

    public void frenar(int decremento) {
        if (decremento <= 0) {
            throw new IllegalArgumentException("El decremento debe ser positivo");
        }
        velocidad = Math.max(0, velocidad - decremento);
    }

    // Velocidad máxima por defecto; las subclases pueden redefinirla
    public int getVelocidadMaxima() {
        return 180;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public int getPotencia() {
        return potencia;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public boolean isEnMarcha() {
        return enMarcha;
    }

    public void pintar(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Vehiculo{matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo
                + ", color=" + color + ", velocidad=" + velocidad + " km/h}";
    }
}
```

### Coche.java

```java
// Coche.java
public class Coche extends Vehiculo {

    private final int numPuertas;

    public Coche(String matricula, String marca, String modelo, String color,
                 int potencia, int numPuertas) {
        super(matricula, marca, modelo, color, potencia);   // construye la parte Vehiculo
        if (numPuertas <= 0) {
            throw new IllegalArgumentException("El número de puertas debe ser positivo");
        }
        this.numPuertas = numPuertas;
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    @Override
    public int getVelocidadMaxima() {
        return 220;
    }

    @Override
    public String toString() {
        return super.toString() + " | Coche{puertas=" + numPuertas + "}";
    }
}
```

### Camion.java

```java
// Camion.java
public class Camion extends Vehiculo {

    private final double cargaMaxima;      // en kg

    public Camion(String matricula, String marca, String modelo, String color,
                  int potencia, double cargaMaxima) {
        super(matricula, marca, modelo, color, potencia);
        if (!Double.isFinite(cargaMaxima) || cargaMaxima <= 0) {
            throw new IllegalArgumentException("La carga máxima debe ser positiva y finita");
        }
        this.cargaMaxima = cargaMaxima;
    }

    public double getCargaMaxima() {
        return cargaMaxima;
    }

    @Override
    public int getVelocidadMaxima() {
        return 90;                         // redefine el valor de Vehiculo (180)
    }

    @Override
    public String toString() {
        return super.toString() + " | Camion{cargaMaxima=" + cargaMaxima + " kg}";
    }
}
```

### PruebaHerencia.java

```java
// PruebaHerencia.java
public class PruebaHerencia {
    public static void main(String[] args) {
        Coche coche = new Coche("5671BCD", "Ford", "Focus", "rojo", 130, 5);
        Camion camion = new Camion("1234XYZ", "Volvo", "FH", "blanco", 460, 18000);

        coche.ponerEnMarcha();
        camion.ponerEnMarcha();
        coche.acelerar(250);               // acelerar() está en Vehiculo
        camion.acelerar(250);

        System.out.println("Coche: " + coche.getVelocidad() + " km/h");
        System.out.println("Camión: " + camion.getVelocidad() + " km/h");

        coche.pintar("negro");             // método heredado
        System.out.println(coche);
    }
}
```

Salida esperada:

```text
Coche: 220 km/h
Camión: 90 km/h
Vehiculo{matricula=5671BCD, marca=Ford, modelo=Focus, color=negro, velocidad=220 km/h} | Coche{puertas=5}
```

[:material-download: Descargar ejemplo Java (ZIP)](../descargas/HerenciaVehiculos.zip){ .md-button .md-button--primary download="HerenciaVehiculos.zip" }

## Resumen del capítulo

- La **herencia** permite que una subclase reutilice y especialice la superclase.
- Debe cumplirse la relación **«es-un»**.
- En Java: `extends`, `super(...)` en el constructor, `super.metodo()` y `@Override`.
- Los constructores **no se heredan**; el de la superclase se invoca con `super(...)`.
- Java solo admite **herencia simple** entre clases.
- En UML: flecha con triángulo hueco hacia la superclase.

## Actividades

**Actividad 1.** Indica en cuáles de estas parejas tiene sentido la herencia y justifica con el test «es-un»: (a) `Furgoneta` / `Vehiculo`; (b) `Coche` / `Motor`; (c) `Moto` / `Vehiculo`; (d) `Flota` / `Vehiculo`.

??? success "Solución"
    - (a) **Sí**: una furgoneta *es un* vehículo.
    - (b) **No**: un coche *tiene un* motor. Es composición, no herencia.
    - (c) **Sí**: una moto *es un* vehículo.
    - (d) **No**: una flota *no es* un vehículo; *está formada por* vehículos. Es una agregación.

**Actividad 2.** Escribe la clase `Furgoneta`, que en este modelo simplificado se considera una subclase de `Camion`, cuya velocidad máxima es 130 km/h.

??? success "Solución"
    ```java
    // Furgoneta.java
    public class Furgoneta extends Camion {

        public Furgoneta(String matricula, String marca, String modelo, String color,
                         int potencia, double cargaMaxima) {
            super(matricula, marca, modelo, color, potencia, cargaMaxima);
        }

        @Override
        public int getVelocidadMaxima() {
            return 130;
        }
    }
    ```

**Actividad 3.** ¿Qué imprime este programa? Explica el orden.

```java
// PruebaOrden.java
class A {
    A() { System.out.println("Constructor de A"); }
}

class B extends A {
    B() { System.out.println("Constructor de B"); }
}

class C extends B {
    C() { System.out.println("Constructor de C"); }
}

public class PruebaOrden {
    public static void main(String[] args) {
        new C();
    }
}
```

??? success "Solución"
    ```text
    Constructor de A
    Constructor de B
    Constructor de C
    ```
    Aunque `B` y `C` no escriben `super()`, el compilador lo añade implícitamente. Por eso se construye siempre **de arriba abajo**: primero la superclase.

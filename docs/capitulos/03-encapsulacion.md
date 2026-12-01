# 3. Encapsulación

En los capítulos anteriores hemos estudiado cómo definir clases, crear objetos e interactuar con ellos mediante la invocación de métodos.

Sin embargo, al diseñar una clase no solo debemos determinar qué atributos y métodos necesita, sino también establecer qué elementos pueden ser utilizados desde otras clases y cuáles deben permanecer restringidos al uso interno.

En este capítulo estudiaremos la **encapsulación**, uno de los principios fundamentales de la programación orientada a objetos, que permite organizar los datos y las operaciones de una clase, controlar el acceso a sus miembros y proteger el estado de sus objetos.

Continuaremos utilizando la clase `Coche` desarrollada en los capítulos anteriores para analizar cómo aplicar este principio en Java.

## 3.1. Concepto de encapsulación

La **encapsulación** es un principio de la programación orientada a objetos que consiste en agrupar los datos y las operaciones que trabajan sobre ellos en una misma unidad, la clase, estableciendo mecanismos que permiten controlar el acceso a sus miembros.

Mediante la encapsulación, una clase determina qué información y operaciones están disponibles desde el exterior y cuáles forman parte de su implementación interna.

De esta forma, los objetos pueden utilizarse a través de las operaciones que proporciona su clase, sin necesidad de conocer cómo están implementadas internamente.

Podemos representar gráficamente este concepto mediante un objeto de la clase `Coche`:

![Representación gráfica de la encapsulación de un objeto de la clase Coche](../img/encapsulacion-coche.png)

En la figura, el círculo interior representa los atributos privados que almacenan el estado del objeto, mientras que el anillo exterior muestra algunas de las operaciones públicas que permiten interactuar con él. El acceso a los datos se controla mediante los métodos de la clase, sin necesidad de conocer los detalles de su implementación interna.

Esta es una representación conceptual simplificada: no muestra todos los miembros de la clase ni representa la distribución real del objeto en memoria.

### Encapsulación y ocultación de información

Aunque están estrechamente relacionados, la encapsulación y la ocultación de información son conceptos que conviene distinguir.

| Concepto | Descripción |
|---|---|
| **Encapsulación** | Agrupa los datos y las operaciones relacionadas con ellos en una misma unidad y permite controlar el acceso a sus miembros. |
| **Ocultación de información** (*information hiding*) | Consiste en mantener ocultos aquellos detalles internos de implementación que no necesitan conocer los usuarios de una clase. |

En Java, los modificadores de acceso permiten aplicar estos principios estableciendo diferentes niveles de visibilidad para los miembros de una clase.

!!! example "Ejemplo del mundo real"

    Para conducir un coche no es necesario conocer el funcionamiento interno de su motor, su sistema de transmisión o su sistema de frenado.

    El conductor utiliza determinados elementos, como el volante, el acelerador y el pedal del freno, que le permiten interactuar con el vehículo.

    Los mecanismos internos realizan las operaciones necesarias en respuesta a las acciones del conductor.

    De forma similar, en programación orientada a objetos podemos utilizar los métodos que proporciona una clase sin necesidad de conocer los detalles de su implementación.

### Interfaz pública e implementación interna

Desde el punto de vista del diseño de una clase, podemos distinguir dos partes:

- **Interfaz pública:** conjunto de miembros accesibles públicamente que permiten utilizar la clase e interactuar con sus objetos.
- **Implementación interna:** datos, algoritmos y mecanismos utilizados por la clase para realizar sus operaciones.

Por ejemplo, en la clase `Coche`, los métodos `ponerEnMarcha()`, `acelerar()`, `frenar()` y `getVelocidad()` forman parte de su interfaz pública.

Sin embargo, los atributos que almacenan la velocidad y el estado del motor, así como los mecanismos utilizados para validar y modificar estos valores, forman parte de su implementación interna.

```mermaid
flowchart LR
    A["Código de otras clases"]
    subgraph C["Clase Coche"]
        direction TB
        subgraph I["Interfaz pública"]
            M1["ponerEnMarcha()"]
            M2["acelerar()"]
            M3["frenar()"]
            M4["getVelocidad()"]
        end
        subgraph P["Implementación interna"]
            D1["Atributos privados"]
            D2["Validaciones"]
            D3["Métodos auxiliares privados"]
        end
        I --> P
    end
    A --> I
```

El código de otras clases utiliza las operaciones de la interfaz pública. La clase es responsable de gestionar sus datos internos y realizar las operaciones correspondientes.

!!! note "Interfaz pública de una clase"

    En este contexto, el término interfaz pública hace referencia al conjunto de miembros públicos que una clase ofrece para su utilización.

    No debe confundirse con el tipo `interface` de Java, que estudiaremos en capítulos posteriores.

### Objetivos de la encapsulación

La aplicación de este principio permite:

- Controlar el acceso a los datos de los objetos.
- Proteger su estado frente a modificaciones no válidas.
- Ocultar detalles internos de implementación.
- Definir claramente las operaciones disponibles desde el exterior.
- Reducir la dependencia entre las diferentes clases de una aplicación.
- Facilitar el mantenimiento y la evolución del código.

!!! important "Idea fundamental"

    Una clase no debe exponer todos sus datos y operaciones, sino únicamente aquellos elementos necesarios para su utilización.

    Los detalles internos deben permanecer ocultos siempre que no exista una razón para permitir su acceso.

## 3.2. Modificadores de acceso

En Java el grado de ocultamiento se controla con los **modificadores de acceso**, que se aplican a atributos, métodos y constructores. Todo lo que hay en una clase es siempre accesible desde el código de **esa misma clase**; los modificadores regulan el acceso desde **otras** clases.

| Modificador | Misma clase | Mismo paquete | Subclase (otro paquete) | Resto |
|---|:---:|:---:|:---:|:---:|
| `private` | ✔ | ✘ | ✘ | ✘ |
| *(ninguno)* — paquete | ✔ | ✔ | ✘ | ✘ |
| `protected` | ✔ | ✔ | ✔ | ✘ |
| `public` | ✔ | ✔ | ✔ | ✔ |

!!! tip "Regla práctica"
    Atributos **`private`**; métodos **`public`** solo para los servicios que quieres ofrecer; métodos **`private`** para el trabajo interno. Abre el acceso únicamente cuando haya una razón.

## 3.3. El problema de no encapsular

Observa qué ocurre si dejamos la velocidad de un coche al alcance de cualquiera:

```java
public class CocheInseguro {
    public int velocidad;      // ¡cualquiera puede modificarlo!
}
```

```java
CocheInseguro c = new CocheInseguro();
c.velocidad = -300;            // nadie lo impide: velocidad negativa
c.velocidad = 900;             // ni un coche que supera los 900 km/h
```

Cualquier parte del programa puede dejar el objeto en un estado **inválido**, y si hay un error será imposible saber dónde se produjo.

## 3.4. La solución: atributos privados y métodos que controlan el acceso

Con atributos privados, la velocidad solo cambia a través de los métodos de la propia clase, que **comprueban** que lo que se pide tiene sentido. Así queda la clase `Coche` del [capítulo 1](01-clases.md) una vez encapsulada:

```java
// Coche.java
public class Coche {

    public static final int VELOCIDAD_MAXIMA = 220;   // constante pública: nadie puede cambiarla
    private static int totalCoches = 0;

    private final String matricula;
    private String marca;
    private String modelo;
    private String color;
    private int potencia;
    private int velocidad;
    private boolean enMarcha;

    public Coche(String matricula, String marca, String modelo, String color, int potencia) {
        if (potencia <= 0) {
            throw new IllegalArgumentException("La potencia debe ser positiva");
        }
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.potencia = potencia;
        this.velocidad = 0;
        this.enMarcha = false;
        totalCoches++;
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
            throw new IllegalStateException("El coche está parado: hay que ponerlo en marcha");
        }
        velocidad = limitarAMaxima(velocidad + incremento);
    }

    public void frenar(int decremento) {
        if (decremento <= 0) {
            throw new IllegalArgumentException("El decremento debe ser positivo");
        }
        velocidad = Math.max(0, velocidad - decremento);
    }

    public void frenar() {
        velocidad = 0;
    }

    // Método auxiliar privado: utilidad interna, no forma parte del servicio
    private static int limitarAMaxima(int valor) {
        return Math.min(valor, VELOCIDAD_MAXIMA);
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

    public static int getTotalCoches() {
        return totalCoches;
    }

    @Override
    public String toString() {
        return "Coche{matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo
                + ", color=" + color + ", potencia=" + potencia + " CV"
                + ", velocidad=" + velocidad + " km/h, enMarcha=" + enMarcha + "}";
    }
}
```

```java
// PruebaEncapsulacion.java
public class PruebaEncapsulacion {
    public static void main(String[] args) {
        Coche coche = new Coche("5671BCD", "Ford", "Focus", "rojo", 130);

        try {
            coche.acelerar(50);                       // el coche aún no está en marcha
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        coche.ponerEnMarcha();
        coche.acelerar(150);
        System.out.println("Velocidad: " + coche.getVelocidad());

        coche.acelerar(150);                          // intenta superar el máximo
        System.out.println("Velocidad: " + coche.getVelocidad());

        try {
            coche.acelerar(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

```text
Error: El coche está parado: hay que ponerlo en marcha
Velocidad: 150
Velocidad: 220
Error: El incremento debe ser positivo
```

!!! note "Sobre `throw` y `try/catch`"
    `throw new IllegalArgumentException(...)` interrumpe la ejecución e informa de que alguien ha usado el método de forma incorrecta. `try/catch` permite capturar ese error y reaccionar. Las excepciones se estudian con detalle en el módulo de Programación.

## 3.5. Getters y setters

Para leer o modificar un atributo privado desde fuera se ofrecen métodos públicos:

- **Getter** (*de consulta*): devuelve el valor. Por convención `getColor()`, o `isEnMarcha()` para booleanos.
- **Setter** (*de modificación*): asigna un valor nuevo. Por convención `setColor(...)`; en `Coche` lo hemos llamado `pintar(...)` porque expresa mejor la acción.

La ventaja de un método de modificación frente a un atributo público es que puede **validar** el valor antes de aceptarlo.

!!! warning "No generes getters y setters por inercia"
    Encapsular **no** significa crear un getter y un setter para cada atributo. Eso solo traslada el problema. Pregúntate para cada atributo: ¿necesita leerse desde fuera? ¿Debe poder cambiarse? En `Coche`:

    - **No existe `setVelocidad`**: la velocidad solo cambia con `acelerar` y `frenar`, que mantienen el coche en un estado coherente.
    - **No existe `setMatricula`**: la matrícula es `final`, identifica al coche y no cambia.
    - **Sí existe `pintar`**: cambiar el color es una operación legítima.

## 3.6. Métodos privados auxiliares

No todos los métodos de una clase son servicios para el exterior. `limitarAMaxima` es una utilidad **interna** que `acelerar` usa para no superar la velocidad máxima. Al ser `private`, ninguna otra clase puede llamarla, y podemos cambiarla o eliminarla sin afectar a nadie. Es el tipo de método **auxiliar** que vimos en el [capítulo 1](01-clases.md#tipos-de-metodos).

## 3.7. Por qué compensa

- **Protege la coherencia** del objeto: no puede quedar en un estado inválido.
- **Localiza los errores**: si la velocidad es incorrecta, el fallo está en la clase `Coche`, no en cualquier parte del programa.
- **Permite cambiar la implementación** sin afectar a quien usa la clase. Si mañana `Coche` guarda la velocidad en metros por segundo en lugar de km/h, basta con cambiar dentro de la clase:

```java
private double velocidadMs;      // ahora se guarda en m/s

public int getVelocidad() {
    return (int) Math.round(velocidadMs * 3.6);   // pero se sigue ofreciendo en km/h
}
```

El resto del programa sigue llamando a `getVelocidad()` igual que antes.

## 3.8. En UML

En un diagrama de clases, la visibilidad se indica con un símbolo delante de cada atributo y método:

| Símbolo | Visibilidad | Java |
|:---:|---|---|
| `+` | Pública | `public` |
| `-` | Privada | `private` |
| `#` | Protegida | `protected` |
| `~` | Paquete | *(sin modificador)* |

```mermaid
classDiagram
    class Coche {
        -String matricula
        -String color
        -int velocidad
        -boolean enMarcha
        +Coche(String matricula, String marca, String modelo, String color, int potencia)
        +ponerEnMarcha() void
        +acelerar(int incremento) void
        +frenar(int decremento) void
        +getVelocidad() int
        +pintar(String color) void
        -limitarAMaxima(int valor) int
    }
```

Fíjate en que los atributos son privados (`-`), los servicios públicos (`+`) y el método auxiliar, privado: es la encapsulación hecha visible.

## Resumen del capítulo

- La **encapsulación** oculta los datos y expone solo los servicios del objeto.
- En Java se controla con `private`, *paquete*, `protected` y `public`.
- Atributos **privados**; acceso mediante métodos que pueden **validar**.
- Un setter no es obligatorio: ofrece solo lo que el objeto debe permitir.
- Los métodos **auxiliares** son privados.
- En UML se representa con `+`, `-`, `#` y `~`.

## Actividades

**Actividad 1.** Indica qué modificador de acceso usarías en cada caso y por qué: (a) el atributo `velocidad` de un coche; (b) el método `acelerar`; (c) un método auxiliar que comprueba si una matrícula tiene un formato válido y solo se usa dentro de la clase.

??? success "Solución"
    - (a) `private`: solo la propia clase debe tocar la velocidad.
    - (b) `public`: es un servicio que otros objetos deben poder pedir.
    - (c) `private`: es un detalle interno de la implementación.

**Actividad 2.** Escribe la clase `Deposito` con la capacidad (fija, positiva) y el nivel actual (inicialmente 0). Su método `repostar(double litros)` debe rechazar cantidades no positivas y, si los litros no caben, llenar solo lo que quede libre. Devuelve los litros realmente añadidos.

??? success "Solución"
    ```java
    // Deposito.java
    public class Deposito {
        private final double capacidad;
        private double nivel;

        public Deposito(double capacidad) {
            if (capacidad <= 0) {
                throw new IllegalArgumentException("La capacidad debe ser positiva");
            }
            this.capacidad = capacidad;
        }

        public double repostar(double litros) {
            if (litros <= 0) {
                throw new IllegalArgumentException("Los litros deben ser positivos");
            }
            double libre = capacidad - nivel;
            double anadido = Math.min(litros, libre);   // solo lo que cabe
            nivel += anadido;
            return anadido;
        }

        public double getNivel() {
            return nivel;
        }

        public double getCapacidad() {
            return capacidad;
        }
    }
    ```

**Actividad 3.** ¿Por qué la clase `Coche` no tiene un método `setVelocidad`? ¿Qué problema aparecería si lo tuviera?

??? success "Solución"
    Con `setVelocidad(int)` cualquier clase podría asignar la velocidad que quisiera, saltándose las comprobaciones de `acelerar` y `frenar` (por ejemplo, dejarla negativa, superar la máxima o acelerar con el coche parado). Sin él, la única forma de cambiar la velocidad es mediante operaciones que mantienen el objeto coherente.

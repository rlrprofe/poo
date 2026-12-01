# 2. Objetos

En el [capítulo anterior](01-clases.md) estudiamos cómo definir una clase en Java, estableciendo los atributos que representan su estructura, los métodos que definen su comportamiento y los constructores que permiten inicializar sus objetos.

En este capítulo estudiaremos cómo crear objetos a partir de una clase, cómo interactuar con ellos mediante la invocación de métodos y cómo gestiona Java las referencias a los objetos durante la ejecución de un programa.

Continuaremos utilizando la clase `Coche` desarrollada en el capítulo anterior como ejemplo de referencia.

## 2.1. Concepto de objeto

Un **objeto** es una instancia de una clase que se crea durante la ejecución de un programa.

Mientras que una clase define la estructura y el comportamiento común de sus objetos, cada objeto constituye una instancia concreta de esa clase y dispone de sus propios valores en los atributos de instancia.

Los objetos pueden representar tanto entidades del mundo real, como un coche, un alumno o un producto, como entidades abstractas, como una reserva, una operación bancaria o una conexión a una base de datos.

### Diferencias entre clase y objeto

Una clase define un modelo a partir del cual podemos crear objetos. Cada objeto representa una instancia concreta de dicho modelo.

Por ejemplo, la clase `Coche` define los atributos y métodos comunes a todos los coches que queremos representar en nuestro programa.

A partir de esta clase podemos crear diferentes objetos, cada uno con sus propios valores de matrícula, marca, modelo, color, potencia y velocidad.

| Clase | Objeto |
|---|---|
| Define un modelo o plantilla. | Es una instancia concreta de una clase. |
| Define los atributos y métodos. | Dispone de sus propios valores en los atributos de instancia y puede ejecutar los métodos de su clase. |
| Define un tipo de referencia en Java. | Es una instancia de ese tipo. |
| Se declara mediante la palabra reservada `class`. | Se crea habitualmente mediante el operador `new`. |
| Ejemplo: clase `Coche`. | Ejemplo: un Ford Focus de color rojo. |

!!! important "Una clase, múltiples objetos"

    A partir de una misma clase podemos crear múltiples objetos.

    Todos ellos comparten la estructura y el comportamiento definidos en la clase, pero cada objeto tiene su propia identidad y puede presentar un estado diferente.

### Identidad, estado y comportamiento

Todo objeto se caracteriza por tres aspectos fundamentales:

| Característica | Descripción | Ejemplo en un objeto de la clase `Coche` |
|---|---|---|
| **Identidad** | Permite distinguir un objeto de cualquier otro, independientemente de los valores de sus atributos. | Dos objetos `Coche` creados de forma independiente tienen identidades diferentes. |
| **Estado** | Conjunto de valores de los atributos de instancia en un momento determinado. | Color rojo, potencia de 130 CV, velocidad de 60 km/h y motor en marcha. |
| **Comportamiento** | Conjunto de operaciones que puede realizar un objeto, definidas mediante los métodos de su clase. | Arrancar, acelerar, frenar o consultar su velocidad. |

#### Identidad

Cada objeto posee una identidad propia que permite distinguirlo de los demás objetos existentes durante la ejecución del programa.

Dos objetos pueden pertenecer a la misma clase y tener exactamente los mismos valores en sus atributos, pero seguir siendo objetos diferentes.

!!! note "Identidad del objeto y atributos identificativos"

    En nuestro modelo, la matrícula permite identificar un vehículo del mundo real.

    Sin embargo, la identidad de un objeto en Java es independiente de los valores de sus atributos.

    Por tanto, es posible crear dos objetos diferentes de la clase `Coche` que tengan asignada la misma matrícula.

#### Estado

El estado de un objeto viene determinado por los valores de sus atributos de instancia en un momento concreto.

Este estado puede modificarse durante la ejecución del programa mediante las operaciones que realiza el objeto.

Por ejemplo, si un coche circula a 60 km/h y aumenta su velocidad en 20 km/h, su estado experimenta el siguiente cambio:

| Atributo | Estado inicial | Estado final |
|---|---|---|
| `matricula` | `5671BCD` | `5671BCD` |
| `color` | `rojo` | `rojo` |
| `velocidad` | 60 km/h | 80 km/h |
| `enMarcha` | `true` | `true` |

Aunque el estado del objeto ha cambiado, su identidad permanece inalterada.

#### Comportamiento

El comportamiento de un objeto viene definido por los métodos de su clase.

Estos métodos permiten realizar operaciones, consultar información o modificar el estado del objeto de acuerdo con las reglas establecidas en su implementación.

Por ejemplo, un objeto de la clase `Coche` puede realizar operaciones como:

- Poner el motor en marcha mediante `ponerEnMarcha()`.
- Aumentar su velocidad mediante `acelerar()`.
- Reducir su velocidad mediante `frenar()`.
- Consultar su velocidad mediante `getVelocidad()`.
- Modificar su color mediante `pintar()`.

Durante la ejecución de un programa orientado a objetos, los objetos pueden interactuar entre sí mediante la invocación de métodos para llevar a cabo las operaciones necesarias para resolver el problema.

## 2.2. Crear objetos: la instanciación

La creación de un objeto a partir de una clase se llama **instanciación**. En Java se hace con el operador `new`, que reserva memoria para el objeto y ejecuta su **constructor**.

```java
Coche coche1 = new Coche("5671BCD", "Ford", "Focus", "rojo", 130);
```

Los tres coches de la ilustración del capítulo anterior se crean así:

```java
// PruebaCoches.java
public class PruebaCoches {
    public static void main(String[] args) {
        // Instanciación: tres objetos de la misma clase
        Coche coche1 = new Coche("5671BCD", "Ford", "Focus", "rojo", 130);
        Coche coche2 = new Coche("4410KLM", "Seat", "Ibiza", "azul", 95);
        Coche coche3 = new Coche("8820HTX", "Renault", "Clio", "blanco", 90);

        // Mensajes: cada objeto cambia su propio estado
        coche1.ponerEnMarcha();
        coche1.acelerar(60);
        coche3.ponerEnMarcha();
        coche3.acelerar(110);

        System.out.println(coche1);
        System.out.println(coche2);
        System.out.println(coche3);
        System.out.println("Coches creados: " + Coche.getTotalCoches());
    }
}
```

```text
Coche{matricula=5671BCD, marca=Ford, modelo=Focus, color=rojo, potencia=130 CV, velocidad=60 km/h, enMarcha=true}
Coche{matricula=4410KLM, marca=Seat, modelo=Ibiza, color=azul, potencia=95 CV, velocidad=0 km/h, enMarcha=false}
Coche{matricula=8820HTX, marca=Renault, modelo=Clio, color=blanco, potencia=90 CV, velocidad=110 km/h, enMarcha=true}
Coches creados: 3
```

Muchas instancias de una misma clase pueden existir **simultáneamente** en memoria, cada una con **sus propios valores**. Observa que al acelerar `coche1` no cambia la velocidad de `coche2`.

La última línea usa el método estático `Coche.getTotalCoches()`: se invoca con el **nombre de la clase** porque el contador es de la clase, no de un objeto.

??? example "Ejemplo complementario: simulación de un coche en movimiento"

    A partir de la clase `Coche` podemos desarrollar un programa que represente visualmente el comportamiento de sus objetos mediante una animación en la consola.

    Durante la simulación se puede observar cómo cambia el estado de un objeto al invocar sus métodos:

    - `ponerEnMarcha()`: pone el motor en marcha.
    - `acelerar(10)`: incrementa la velocidad en 10 km/h.
    - `frenar(10)`: reduce la velocidad en 10 km/h.
    - `getVelocidad()`: permite consultar la velocidad actual.
    - `parar()`: detiene el coche y apaga el motor.

    La animación utiliza la velocidad devuelta por `getVelocidad()` para representar el desplazamiento del coche en la consola.

    !!! important "Objetivo del ejemplo"

        El objetivo es visualizar cómo la invocación de métodos permite consultar y modificar el estado de un objeto. Se reutiliza la clase `Coche` del capítulo anterior sin modificarla.

        El código encargado de la animación utiliza técnicas adicionales que no forman parte de los contenidos de este capítulo y que no es necesario comprender en este momento.

    [:material-download: Descargar simulación de coches (ZIP)](../descargas/SimulacionCoches.zip){ .md-button .md-button--primary download="SimulacionCoches.zip" }

    Descomprime el fichero ZIP, abre la carpeta en Visual Studio Code y ejecuta la clase `SimulacionCoches` desde la terminal integrada. También puedes utilizar los siguientes comandos desde el directorio que contiene ambos ficheros Java:

    ```bash
    javac -encoding UTF-8 Coche.java SimulacionCoches.java
    java SimulacionCoches
    ```

    La animación requiere una terminal compatible con secuencias ANSI.

## 2.3. Mensajes: cómo colaboran los objetos

Un sistema orientado a objetos es un conjunto de objetos que **interactúan enviándose mensajes**. Mediante un mensaje, un objeto solicita un servicio a otro. El objeto que lo recibe es quien decide **cómo** llevarlo a cabo.

```mermaid
sequenceDiagram
    participant P as programa
    participant C as coche1
    P->>C: ponerEnMarcha()
    P->>C: acelerar(60)
    P->>C: getVelocidad()
    C-->>P: 60
```

!!! note "Mensaje = llamada a un método"
    En Java, enviar el mensaje `acelerar(60)` al objeto `coche1` se escribe `coche1.acelerar(60);`. El objeto que recibe el mensaje ejecuta el método correspondiente **de su clase**.

## 2.4. Identidad y estado

Dos conceptos que conviene distinguir bien:

- **Identidad.** Dos coches con idéntico valor en todos sus atributos siguen siendo **dos objetos distintos**. La identidad no depende de los valores.
- **Estado.** Es el conjunto de valores de los atributos en un instante dado, y **cambia con el tiempo** cuando el objeto recibe mensajes.

| | Antes de `acelerar(20)` | Después de `acelerar(20)` |
|---|---|---|
| `velocidad` | 60 km/h | 80 km/h |
| `matricula` | 5671BCD | 5671BCD |

La velocidad (estado) ha cambiado; la matrícula (que identifica al coche) no.

## 2.5. Referencias a objetos

Una variable cuyo tipo es una clase **no contiene el objeto**, sino una **referencia** (la «dirección») a él. Declarar la variable no crea ningún objeto: el objeto se crea con `new`.

```java
Coche miCoche;                                   // referencia: vale null
miCoche = new Coche("1111AAA", "Opel", "Corsa", "gris", 75);   // ahora apunta a un objeto
```

Dos variables pueden referirse **al mismo objeto**. Copiar una referencia no copia el objeto. El operador `==` compara referencias, es decir, pregunta «¿son el mismo objeto?»:

```java
// PruebaIdentidad.java
public class PruebaIdentidad {
    public static void main(String[] args) {
        Coche x = new Coche("2222BBB", "Seat", "Ibiza", "azul", 95);
        Coche y = new Coche("2222BBB", "Seat", "Ibiza", "azul", 95);   // mismos valores, otro objeto
        Coche z = x;                                                   // z apunta al MISMO objeto que x

        System.out.println("x == y: " + (x == y));
        System.out.println("x == z: " + (x == z));

        x.pintar("verde");
        System.out.println("Color de x: " + x.getColor());
        System.out.println("Color de y: " + y.getColor());
        System.out.println("Color de z: " + z.getColor());
    }
}
```

```text
x == y: false
x == z: true
Color de x: verde
Color de y: azul
Color de z: verde
```

`x` e `y` tienen los mismos valores pero son objetos distintos (identidades distintas). `x` y `z` son **dos nombres para un único objeto**: pintar uno cambia lo que ve el otro.

Una referencia que vale `null` no apunta a ningún objeto. Enviarle un mensaje provoca el error `NullPointerException`:

```java
Coche c = null;
c.ponerEnMarcha();    // NullPointerException en tiempo de ejecución
```

### El recolector de basura

Los objetos consumen memoria mientras existen. En Java **no tienes que liberarla a mano**: un proceso llamado **recolector de basura** (*garbage collector*) detecta los objetos a los que ya no apunta ninguna referencia y recupera su espacio.

```java
Coche c = new Coche("3333CCC", "Fiat", "Panda", "blanco", 70);
c = new Coche("4444DDD", "Kia", "Rio", "negro", 85);   // el Fiat queda sin referencias
```

## Resumen del capítulo

- Un **objeto** es una **instancia** de una clase, con identidad, estado y comportamiento.
- Se crea con `new`, que ejecuta el constructor; cada objeto tiene **sus propios valores**.
- Los objetos **colaboran** enviándose **mensajes** (llamadas a métodos).
- La **identidad** distingue a un objeto de otro aunque tengan el mismo estado; el **estado** cambia con el tiempo.
- Las variables guardan **referencias**: dos referencias pueden apuntar al mismo objeto, y `null` no apunta a ninguno.

## Actividades

**Actividad 1.** ¿Qué imprime este programa? Explica por qué.

```java
// PruebaActividad.java
public class PruebaActividad {
    public static void main(String[] args) {
        Coche a = new Coche("0001AAA", "Opel", "Corsa", "gris", 75);
        Coche b = new Coche("0001AAA", "Opel", "Corsa", "gris", 75);
        Coche c = a;
        c.pintar("negro");
        System.out.println(a.getColor());
        System.out.println(b.getColor());
        System.out.println(a == c);
    }
}
```

??? success "Solución"
    ```text
    negro
    gris
    true
    ```
    `c` es una copia de la **referencia** de `a`, así que ambas apuntan al mismo objeto y pintar `c` cambia lo que ve `a`. `b` es otro objeto distinto, aunque sus valores coincidan.

**Actividad 2.** Escribe un programa que cree un `Coche`, lo ponga en marcha, lo acelere a 80 km/h, lo frene 30 km/h y muestre la velocidad final.

??? success "Solución"
    ```java
    // PruebaMensajes.java
    public class PruebaMensajes {
        public static void main(String[] args) {
            Coche coche = new Coche("5555EEE", "Toyota", "Yaris", "plata", 100);
            coche.ponerEnMarcha();
            coche.acelerar(80);
            coche.frenar(30);
            System.out.println("Velocidad final: " + coche.getVelocidad() + " km/h");
        }
    }
    ```

    ```text
    Velocidad final: 50 km/h
    ```

**Actividad 3.** Retoma la clase `Bicicleta` del capítulo anterior y añade un **contador estático** que indique cuántas bicicletas se han creado, con el método estático `getTotalBicicletas()`.

??? success "Solución"
    ```java
    // Bicicleta.java
    public class Bicicleta {
        private static int totalBicicletas = 0;   // compartido por todas
        private String marca;
        private int marchas;

        public Bicicleta(String marca, int marchas) {
            this.marca = marca;
            this.marchas = marchas;
            totalBicicletas++;                    // cada instanciación suma una
        }

        public int getMarchas() {
            return marchas;
        }

        public static int getTotalBicicletas() {
            return totalBicicletas;
        }

        @Override
        public String toString() {
            return "Bicicleta{marca=" + marca + ", marchas=" + marchas + "}";
        }
    }
    ```
    Tras `new Bicicleta("Orbea", 21); new Bicicleta("BH", 18);`, la llamada `Bicicleta.getTotalBicicletas()` devuelve `2`.

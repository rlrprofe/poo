# 8. Puente hacia UML

A lo largo del curso cada concepto ha ido acompañado de un recuadro «En UML». Este último capítulo los reúne: es la **tabla de traducción** entre la forma de pensar (objetos y clases), la forma de programar (Java) y la forma de dibujar (UML).

## 8.1. Introducción a UML

UML (Unified Modeling Language) es un lenguaje de modelado visual que permite describir la estructura y el comportamiento de un sistema. No es un lenguaje de programación ni prescribe una metodología de desarrollo. Un mismo modelo puede implementarse en Java u otros lenguajes.

## 8.2. Representación de clases en UML

Una clase se representa habitualmente mediante un rectángulo con tres compartimentos: nombre, atributos y operaciones. Pueden omitirse compartimentos cuando no son relevantes para el propósito del diagrama.

![Anatomía de una clase UML](../img/uml-clase.svg)

La sintaxis de un atributo es `visibilidad nombre : Tipo`; la de una operación es `visibilidad nombre(parámetro : Tipo) : TipoRetorno`. Una operación especifica un comportamiento; un método Java proporciona su implementación. Los constructores también pueden representarse cuando interesa mostrar cómo se crean las instancias.

| Símbolo | Visibilidad Java |
|---|---|
| `+` | `public` |
| `-` | `private` |
| `#` | `protected` |
| `~` | De paquete |

Los miembros de clase (`static`) se subrayan. Los nombres de clases y operaciones abstractas se escriben en cursiva o se indican mediante `{abstract}`. Una interfaz se identifica mediante `«interface»`.

## 8.3. Representación de relaciones entre clases

![Símbolos de las relaciones UML](../img/uml-relaciones.svg)

La generalización y la realización apuntan al tipo más general o a la interfaz, respectivamente. El rombo de agregación o composición se coloca en el extremo del todo. Una flecha de navegabilidad indica hacia qué extremo se puede navegar; no indica por sí misma propiedad exclusiva.

La multiplicidad junto a un extremo indica cuántas instancias de ese extremo pueden relacionarse con una instancia del extremo contrario. Por ejemplo, cada alquiler corresponde a un vehículo (`1`), mientras que un vehículo puede estar relacionado con cero o muchos alquileres históricos (`0..*`). Java no impone automáticamente estas restricciones: hay que implementarlas.

## 8.4. Tabla de correspondencia

| Concepto de POO | En Java | En un diagrama de clases UML |
|---|---|---|
| **Clase** | `public class Coche { ... }` | Rectángulo con tres compartimentos: nombre, atributos y operaciones |
| **Atributo** | `private int velocidad;` | `- velocidad : int` en el compartimento de atributos |
| **Método** | `public void acelerar(int incremento)` | `+ acelerar(incremento : int) : void` en el compartimento de operaciones |
| **Visibilidad** | `public` · `private` · `protected` · paquete | `+` · `-` · `#` · `~` |
| **Atributo / método estático** | `static int totalCoches` | Subrayado (en herramientas gráficas) |
| **Herencia** | `class Coche extends Vehiculo` | Flecha continua con triángulo hueco hacia la superclase |
| **Clase abstracta** | `abstract class Vehiculo` | Nombre en cursiva o `{abstract}` |
| **Interfaz** | `interface Alquilable` | Palabra clave `«interface»` |
| **Implementación de interfaz** | `class PlazaGaraje implements Alquilable` | Flecha discontinua con triángulo hueco hacia la interfaz |
| **Asociación** | Atributo del otro tipo (`Vehiculo vehiculo` en `Alquiler`) | Línea continua (con flecha si es dirigida) |
| **Agregación** | Referencias a partes independientes (`Flota`) | Línea con **rombo hueco** en el lado del todo |
| **Composición** | Partes de pertenencia exclusiva y ciclo de vida dependiente (`Alquiler` y sus `Extra`) | Línea con **rombo relleno** en el lado del todo |
| **Dependencia** | Parámetro o variable local (`EstacionITV.inspeccionar(Vehiculo)`) | Flecha discontinua |
| **Cardinalidad** | Atributo simple o colección | `1`, `0..1`, `*`, `1..*`... junto a cada extremo |
| **Objeto** | `new Coche(...)` | *(No aparece en un diagrama de clases: este describe clases, no objetos concretos)* |

!!! note "Notación formal y Mermaid"
    Los esquemas SVG utilizan la notación UML formal. Mermaid admite una sintaxis propia para describir los miembros y las relaciones; por eso los bloques de código de los diagramas pueden conservar el orden de tipos de Java y la anotación `<<abstract>>`.

## 8.5. Cómo leer un diagrama de clases

Ante un diagrama de clases, recórrelo siempre en este orden:

1. **Las clases**: ¿qué entidades se modelan en el sistema? ¿Alguna es abstracta o una interfaz?
2. **El interior de cada clase**: ¿qué datos guarda (atributos) y qué operaciones ofrece (métodos públicos `+`)?
3. **La herencia y las interfaces**: ¿qué clases son tipos de otras? (triángulos huecos)
4. **Las demás relaciones**: ¿quién conoce, contiene o usa a quién? Mira el tipo de línea, los rombos y las **cardinalidades**.

## 8.6. Del código Java al diagrama UML

Considera este fragmento de `Alquiler`:

```java
private final Vehiculo vehiculo;
private final List<Extra> extras = new ArrayList<>();
public double getTotal() { /* cálculo */ return 0; }
```

Primero identificamos la clase y sus miembros. Después distinguimos los atributos simples de las referencias a otros tipos del modelo. El método `getTotal` se representa como `+ getTotal() : double`. Las referencias se pueden representar mediante asociaciones, evitando duplicar la misma propiedad en el compartimento de atributos.

La elección de composición para `Extra` procede de los requisitos de pertenencia exclusiva y ciclo de vida, no de la presencia de `new` o de `final`.

## 8.7. Del diagrama UML al código Java

```mermaid
classDiagram
    class Alquilable {
        <<interface>>
        +costeAlquiler(int dias) double
    }
    class PlazaGaraje {
        -String codigo
        +costeAlquiler(int dias) double
    }
    Alquilable <|.. PlazaGaraje
```

El triángulo hueco con línea discontinua se traduce en `implements`. El atributo privado se declara con su tipo y la operación pública se implementa respetando su contrato. El diagrama no determina por sí solo el algoritmo ni la tarifa: estos proceden de los requisitos del capítulo 7.

```java
public class PlazaGaraje implements Alquilable {
    private final String codigo;

    public PlazaGaraje(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public double costeAlquiler(int dias) {
        if (dias <= 0) {
            throw new IllegalArgumentException("Los días deben ser positivos");
        }
        return 5.0 * dias;
    }
}
```

## 8.8. Caso práctico integrado: empresa de alquiler

El diagrama del caso práctico del [capítulo 7](07-caso-practico.md) condensa todo el curso. Esta es una versión reducida, con lo esencial de cada clase:

```mermaid
classDiagram
    class Alquilable {
        <<interface>>
        +costeAlquiler(int dias) double
    }
    class Vehiculo {
        <<abstract>>
        -String matricula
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
    class PlazaGaraje {
        -String codigo
    }
    class Conductor {
        -String dni
        -String nombre
    }
    class Flota {
        -String nombre
    }
    class Alquiler {
        -int dias
        +getTotal() double
    }
    class Extra {
        -String descripcion
        -double precioDia
    }
    Alquilable <|.. Vehiculo
    Alquilable <|.. PlazaGaraje
    Vehiculo <|-- Coche
    Vehiculo <|-- Camion
    Flota "0..*" o-- "0..*" Vehiculo : agrupa
    Alquiler "*" --> "1" Vehiculo : de
    Alquiler "*" --> "1" Conductor : para
    Alquiler "1" *-- "0..*" Extra : incluye
```

Léelo con los cuatro pasos de la sección 8.5:

1. Hay nueve elementos: la interfaz `Alquilable`, la clase abstracta `Vehiculo`, sus subclases `Coche` y `Camion`, y las clases `PlazaGaraje`, `Conductor`, `Flota`, `Alquiler` y `Extra`.
2. Todos los atributos son privados (`-`); los servicios son públicos (`+`).
3. `Coche` y `Camion` son `Vehiculo`; `Vehiculo` y `PlazaGaraje` cumplen el contrato `Alquilable`. `Coche` y `Camion` **redefinen** `getVelocidadMaxima()`.
4. Una `Flota` agrupa **cero o muchos** vehículos (que existen sin ella). Cada `Alquiler` es de **un** vehículo y **un** conductor, y **compone** sus extras: sin alquiler no hay extras.

## 8.9. Del diagrama de clases al diagrama de objetos

Un diagrama de objetos muestra instancias concretas y enlaces en un momento determinado. El encabezado subrayado `focus : Coche` identifica una instancia de `Coche`; sus atributos muestran valores, no tipos. Dos objetos de la misma clase pueden presentar estados diferentes.

![Instancias y enlaces del caso práctico](../img/uml-objetos.svg)

## 8.10. Otros diagramas UML

El diagrama de clases describe la estructura estática. Otros diagramas complementan esa perspectiva:

| Diagrama | Qué representa | Ejemplo |
|---|---|---|
| Casos de uso | Objetivos de los actores respecto al sistema | Contratar un alquiler |
| Secuencia | Interacciones ordenadas entre participantes | Calcular el total de un alquiler |
| Actividades | Flujo de acciones y decisiones | Tramitar un alquiler |
| Máquina de estados | Estados y transiciones | Motor apagado o en marcha |

```mermaid
sequenceDiagram
    participant M as Main
    participant A as alquiler:Alquiler
    participant V as focus:Coche
    M->>A: getTotal()
    A->>V: costeAlquiler(3)
    V-->>A: 120.0
    Note over A: Suma los extras: 25.5
    A-->>M: 145.5
```

## Resumen del capítulo

- Cada concepto de POO tiene una forma de escribirse en Java y otra de dibujarse en UML.
- Un diagrama de clases muestra **clases y relaciones**, no objetos concretos.
- Se lee en cuatro pasos: clases, interior, herencia/interfaces y relaciones.

!!! tip "Siguiente paso"
    Con estas bases estás preparado para aprender UML en profundidad: cómo se diseña un diagrama de clases a partir de unos requisitos y qué otros diagramas ayudan a modelar un sistema.

## Actividades

**Actividad 1.** Escribe el diagrama de clases que corresponde a este código esquemático. Supón que cada seguro pertenece exclusivamente a la aseguradora que lo emite y no existe independientemente de ella:

```java
public class Aseguradora {
    private String nombre;
    private List<Seguro> seguros = new ArrayList<>();

    public Seguro contratar(Vehiculo vehiculo, double prima) {
        Seguro s = new Seguro(vehiculo, prima);    // la aseguradora crea sus seguros
        seguros.add(s);
        return s;
    }
}

public class Seguro {
    private Vehiculo vehiculoAsegurado;
    private double prima;

    public Seguro(Vehiculo vehiculoAsegurado, double prima) { ... }
    public double getPrima() { ... }
}
```

??? success "Solución"
    ```mermaid
    classDiagram
        class Aseguradora {
            -String nombre
            +contratar(Vehiculo v, double prima) Seguro
        }
        class Seguro {
            -double prima
            +getPrima() double
        }
        class Vehiculo {
            <<abstract>>
        }
        Aseguradora "1" *-- "0..*" Seguro : emite
        Seguro "*" --> "1" Vehiculo : asegura
    ```
    La lista `seguros` se dibuja como **relación**, no como atributo. Se modela como **composición** si los requisitos establecen que cada seguro pertenece exclusivamente a la aseguradora y depende de ella durante su ciclo de vida. La creación con `new` no basta para deducirlo. El `Vehiculo` llega de fuera y no depende del seguro: es una **asociación** hacia un único vehículo (`1`) desde cada seguro.

**Actividad 2.** Escribe el esqueleto en Java de las clases de este diagrama (la interfaz `Alquilable` ya existe en el paquete `modelo` del capítulo 7; escribe las clases en ese mismo paquete):

```mermaid
classDiagram
    class Alquilable {
        <<interface>>
        +costeAlquiler(int dias) double
    }
    class Patinete {
        -String codigo
    }
    class Segway {
        -String codigo
    }
    class Tienda {
        -String nombre
        +ofrecer(Alquilable a) void
    }
    Alquilable <|.. Patinete
    Alquilable <|.. Segway
    Tienda "1" o-- "0..*" Alquilable : ofrece
```

??? success "Solución"
    ```java
    // modelo/Patinete.java
    package modelo;

    public class Patinete implements Alquilable {

        private final String codigo;

        public Patinete(String codigo) {
            this.codigo = codigo;
        }

        public String getCodigo() {
            return codigo;
        }

        @Override
        public double costeAlquiler(int dias) {
            if (dias <= 0) throw new IllegalArgumentException("Días no válidos");
            return 8.0 * dias;
        }
    }
    ```

    ```java
    // modelo/Segway.java
    package modelo;

    public class Segway implements Alquilable {

        private final String codigo;

        public Segway(String codigo) {
            this.codigo = codigo;
        }

        public String getCodigo() {
            return codigo;
        }

        @Override
        public double costeAlquiler(int dias) {
            if (dias <= 0) throw new IllegalArgumentException("Días no válidos");
            return 15.0 * dias;
        }
    }
    ```

    ```java
    // modelo/Tienda.java
    package modelo;

    import java.util.ArrayList;
    import java.util.List;

    public class Tienda {

        private final String nombre;
        private final List<Alquilable> catalogo = new ArrayList<>();   // cardinalidad 0..*

        public Tienda(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }

        public void ofrecer(Alquilable alquilable) {
            catalogo.add(alquilable);                // agregación: llega de fuera
        }

        public double costeTotal(int dias) {
            double total = 0;
            for (Alquilable a : catalogo) {
                total += a.costeAlquiler(dias);      // polimorfismo
            }
            return total;
        }
    }
    ```
    `Patinete` y `Segway` comparten el contrato sin necesitar una superclase específica común, y por eso `Tienda` trabaja con el tipo `Alquilable`.

**Actividad 3.** Responde mirando el diagrama de la sección 8.8:

1. ¿Puede existir un `Alquiler` sin ningún `Extra`?
2. ¿Puede una `Flota` estar vacía?
3. ¿Se puede escribir `new Vehiculo(...)`?
4. ¿Cuántos conductores tiene un alquiler?
5. Si se borra un `Alquiler`, ¿qué pasa con su `Vehiculo`? ¿Y con sus `Extra`?

??? success "Solución"
    1. **Sí**: la cardinalidad hacia `Extra` es `0..*`.
    2. **Sí**: la cardinalidad hacia `Vehiculo` es `0..*`.
    3. **No**: `Vehiculo` es abstracta (`<<abstract>>`); hay que crear un `Coche` o un `Camion`.
    4. **Uno**: la cardinalidad hacia `Conductor` es `1`.
    5. El `Vehiculo` **sigue existiendo** (es una asociación: existe por sí mismo). Los `Extra` dejan de formar parte del modelo al eliminar el alquiler. En Java, el recolector de basura puede recuperar los objetos cuando dejan de ser alcanzables.


**Actividad 4.** Escribe en notación UML formal un atributo privado `int velocidad` y una operación pública `void frenar(int decremento)`.

??? success "Solución"
    `- velocidad : int` y `+ frenar(decremento : int) : void`.

**Actividad 5.** ¿Qué diagrama utilizarías para representar las llamadas que se producen al calcular el coste de un alquiler? ¿Y para mostrar los valores de dos coches concretos?

??? success "Solución"
    Un diagrama de secuencia para las llamadas y un diagrama de objetos para las instancias concretas.

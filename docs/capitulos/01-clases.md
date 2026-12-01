# 1. Clases

## 1.1. Pensar en objetos

Cuando programas de forma tradicional piensas en **los pasos** que debe seguir el programa: leer un dato, calcular, mostrar el resultado. La **programación orientada a objetos** (POO) cambia la pregunta: ¿**qué entidades intervienen en el problema y cómo se relacionan entre sí?**

Un programa orientado a objetos representa un modelo simplificado de una parte de la realidad o del problema que se desea resolver. Está formado por **objetos** que colaboran enviándose **mensajes**: cada objeto puede realizar determinadas operaciones y solicitar a otros objetos que realicen las suyas. En Java, esta interacción se realiza habitualmente mediante la invocación de métodos. Cada objeto es una **instancia** de una **clase**, y las clases pueden establecer relaciones entre sí, entre ellas la **herencia**. Esta descripción recoge las ideas fundamentales de la definición clásica de Grady Booch.

!!! note "El hilo conductor del curso: los vehículos"
    Todos los ejemplos del curso se desarrollan en el contexto de una empresa de alquiler de vehículos. Partiremos de la clase `Coche` e incorporaremos progresivamente camiones, conductores, alquileres y una flota completa.

## 1.2. Del mundo real a la simulación

Imagina un concesionario que dispone de varios coches. Cada uno de ellos es una entidad diferenciada del mundo real y posee unas **características propias**, como su matrícula, su marca o su color, así como un **estado** en un momento determinado: puede estar parado o circulando a cierta velocidad.

Además, cada coche presenta un **comportamiento**, que se manifiesta a través de las operaciones que puede realizar: arrancar, acelerar o frenar.

La POO traslada estas ideas al software:

| En el mundo real, un coche tiene... | En el programa, un objeto tiene... |
|---|---|
| Una identidad que permite distinguirlo de los demás coches | Una **identidad** propia, independiente de los valores de sus atributos |
| Características como marca, modelo, color y potencia | Datos representados mediante **atributos** |
| Un estado en un momento determinado: parado o a 60 km/h | Un **estado** determinado por los valores de sus atributos de instancia |
| Comportamientos como arrancar, acelerar y frenar | Un **comportamiento** implementado mediante métodos |

Observa los siguientes tres coches:

![Tres coches distintos con los mismos atributos y valores diferentes](../img/coches.svg)

Los tres comparten la definición de los atributos (matrícula, marca, modelo, color, potencia, velocidad y estado del motor) y las operaciones disponibles. Sin embargo, sus valores pueden ser diferentes: el Ford es rojo y circula a 60 km/h, el Seat está parado y el Renault circula a 110 km/h.

La estructura y el comportamiento comunes se definen en una **clase**. Cada coche concreto representado en el programa es un **objeto**.

## 1.3. Qué es una clase

Una **clase** es una plantilla que define la **estructura** (atributos) y el **comportamiento** (métodos) de los objetos que se crean a partir de ella.

En el mundo real clasificamos las entidades en **categorías** según sus características y comportamientos comunes. Por ejemplo, todos los coches pertenecen a la categoría *automóvil*, aunque cada uno tenga su propia matrícula, marca o color.

En programación orientada a objetos, estas categorías pueden representarse mediante **clases**. Los objetos de una misma clase comparten la definición de sus atributos y métodos, aunque cada objeto puede tener sus propios valores en los atributos de instancia.

Una clase tiene una doble naturaleza:

| Como... | Una clase es... |
|---|---|
| **Módulo** | Una unidad de organización del software que reúne datos y operaciones relacionados. |
| **Tipo de dato** | Un tipo de referencia que permite declarar variables y determina las operaciones disponibles según su definición. |

!!! important "Clases y objetos"
    El desarrollo de un programa orientado a objetos consiste en gran medida en definir clases y establecer cómo colaboran sus objetos.

### Abstracción: seleccionar los aspectos relevantes

Una clase no representa todas las características y comportamientos de una entidad del mundo real, sino que constituye un **modelo simplificado** de esta, en el que únicamente se incluyen los aspectos relevantes para el problema que se desea resolver.

Este principio de la programación orientada a objetos se denomina **abstracción**.

Una misma entidad puede representarse mediante diferentes clases en función de las necesidades y los objetivos del sistema que se está desarrollando.

| Sistema | Atributos relevantes | Operaciones |
|---|---|---|
| Concesionario | Marca, modelo, precio, stock, año de fabricación, equipamiento | Consultar precio, aplicar descuento |
| Taller mecánico | Matrícula, kilometraje, historial de averías | Registrar avería, actualizar kilometraje |
| DGT | Matrícula, titular, fecha de la última ITV, multas | Consultar titular, registrar inspección |
| Empresa de alquiler | Matrícula, marca, modelo, precio por día, disponibilidad | Consultar disponibilidad, alquilar, devolver |
| Simulador de conducción | Marca, modelo, color, potencia, velocidad | Arrancar, acelerar, frenar |

En nuestro ejemplo didáctico de alquiler también modelaremos el comportamiento del vehículo durante la conducción, para practicar las operaciones que modifican el estado de un objeto.

!!! tip "La pregunta de diseño"
    Antes de definir una clase, debemos plantearnos:

    - ¿Qué información necesitamos representar?
    - ¿Qué operaciones necesitamos realizar?
    - ¿Qué características y comportamientos podemos omitir porque no son relevantes para nuestro sistema?

    Las respuestas nos ayudarán a determinar los atributos y métodos que debe incluir la clase.

## 1.4. Componentes de una clase

Una clase define la **estructura** y el **comportamiento** de los objetos que se crean a partir de ella. Para ello, dispone de dos tipos principales de miembros:

- **Atributos**: definen la estructura de los objetos y representan la información asociada a ellos.
- **Métodos**: definen su comportamiento mediante las operaciones que pueden realizar.

Además, una clase puede definir **constructores**, cuya finalidad es inicializar los objetos en el momento de su creación.

### Atributos

Los **atributos** representan las características y la información relevante de la entidad que queremos modelar. Definen la estructura de los objetos de una clase.

Cada atributo tiene:

- Un **nombre**, que permite identificarlo.
- Un **tipo de dato**, que determina los valores que puede almacenar.

Por ejemplo, la clase `Coche` puede definir los siguientes atributos:

| Atributo | Tipo de dato | Descripción | Ejemplo de valor |
|---|---|---|---|
| `matricula` | `String` | Matrícula del vehículo | `"5671BCD"` |
| `marca` | `String` | Marca del vehículo | `"Ford"` |
| `modelo` | `String` | Modelo del vehículo | `"Focus"` |
| `color` | `String` | Color del vehículo | `"rojo"` |
| `potencia` | `int` | Potencia del motor en CV | `130` |
| `velocidad` | `int` | Velocidad actual en km/h | `60` |
| `enMarcha` | `boolean` | Indica si el motor está en marcha | `true` |

Aunque los objetos de una misma clase comparten la estructura definida en ella, cada objeto puede almacenar valores diferentes en sus atributos de instancia.

Por ejemplo, dos objetos de la clase `Coche` tendrán los atributos `matricula`, `marca` y `color`, pero los valores almacenados en ellos pueden ser diferentes.

!!! important "Estado de un objeto"
    El conjunto de valores de los atributos de instancia de un objeto en un momento determinado constituye su **estado**.

    El estado de un objeto puede cambiar durante la ejecución del programa. Por ejemplo, cuando un coche acelera, cambia el valor de su atributo `velocidad`.

### Métodos

Los **métodos** implementan las operaciones que pueden realizar los objetos de una clase y definen su **comportamiento**.

Mediante los métodos podemos consultar o modificar el estado de un objeto, realizar cálculos o ejecutar otras operaciones relacionadas con sus responsabilidades.

En Java, la declaración de un método incluye:

- **Nombre**: identifica la operación que realiza.
- **Parámetros**: permiten recibir los datos necesarios para realizar la operación. Un método puede tener cero, uno o varios parámetros.
- **Tipo de retorno**: indica el tipo de dato del valor que devuelve el método. Si no devuelve ningún valor, se utiliza `void`.
- **Cuerpo**: contiene las instrucciones que implementan la operación, en el caso de los métodos concretos.

| Método | Parámetros | Tipo de retorno | Descripción |
|---|---|---|---|
| `ponerEnMarcha()` | Ninguno | `void` | Arranca el motor del coche. |
| `acelerar(int incremento)` | Incremento de velocidad | `void` | Aumenta la velocidad del coche. |
| `frenar(int decremento)` | Reducción de velocidad | `void` | Disminuye la velocidad del coche. |
| `getVelocidad()` | Ninguno | `int` | Devuelve la velocidad actual del coche. |
| `pintar(String color)` | Nuevo color | `void` | Modifica el color del coche. |

Los objetos pueden interactuar entre sí mediante la **invocación de métodos**, solicitando a otros objetos que realicen determinadas operaciones.

!!! tip "Buenas prácticas de programación"
    En programación orientada a objetos se recomienda restringir el acceso directo a los atributos y proporcionar métodos que permitan consultar o modificar sus valores de forma controlada.

    Esta práctica está relacionada con el principio de **encapsulación**, que estudiaremos más adelante.

### Tipos de métodos

Los métodos pueden clasificarse atendiendo a diferentes criterios, como su finalidad, su visibilidad, su pertenencia a la clase o al objeto y su relación con otros métodos.

| Tipo de método | Descripción | Ejemplo |
|---|---|---|
| **De consulta (getter)** | Permite consultar el valor de un atributo. Por convención, su nombre suele comenzar por `get` o, en determinados atributos booleanos, por `is`. | `getVelocidad()`, `getColor()` |
| **De modificación (setter)** | Permite establecer o modificar el valor de un atributo de forma controlada. Por convención, su nombre comienza por `set`. | `setColor(String color)` |
| **De comportamiento** | Implementa una operación propia del objeto, que puede consultar o modificar su estado. | `ponerEnMarcha()`, `acelerar(...)`, `frenar(...)`, `pintar(...)` |
| **Auxiliar** | Implementa una operación de apoyo que puede ser utilizada por otros métodos. Habitualmente se declara privado. | `validarVelocidad(...)` (ejemplo ilustrativo) |
| **De clase (static)** | Pertenece a la clase y puede invocarse sin necesidad de crear un objeto. | `getTotalCoches()` |
| **Redefinido o sobrescrito** | Proporciona una nueva implementación de un método heredado de otra clase. | `toString()` |

Estas categorías **no son excluyentes**, ya que un mismo método puede pertenecer simultáneamente a varias de ellas. Por ejemplo, un método auxiliar también puede ser un método de clase (`static`).

!!! note "Getters y setters"
    No todos los atributos tienen que disponer necesariamente de un getter y un setter. La decisión dependerá de las necesidades del sistema y de las operaciones que queramos permitir sobre los objetos.

### Constructores

Un **constructor** es un elemento especial de una clase cuya finalidad es inicializar los objetos durante su creación.

Los constructores permiten establecer el estado inicial de un objeto, asignando valores a sus atributos y realizando las operaciones de inicialización necesarias.

En Java, los constructores presentan las siguientes características:

- Tienen el mismo nombre que la clase.
- No tienen tipo de retorno, ni siquiera `void`.
- Se invocan habitualmente mediante el operador `new` al crear un objeto.
- Pueden recibir parámetros para inicializar los atributos.
- Una misma clase puede disponer de varios constructores con diferentes listas de parámetros.

Por ejemplo, un constructor de la clase `Coche` podría recibir la matrícula, la marca, el modelo y el color del vehículo para establecer sus valores iniciales.

!!! warning "Un constructor no es un método"
    Aunque su sintaxis es similar a la de los métodos, en Java los constructores no son métodos. Su finalidad es inicializar los objetos durante su creación, mientras que los métodos implementan las operaciones definidas en la clase.

En el siguiente apartado veremos cómo declarar e implementar estos elementos en una clase Java.

## 1.5. La clase `Coche` en Java

En Java, una clase permite definir un nuevo tipo de dato que reúne los atributos y métodos necesarios para representar una entidad. También puede incluir constructores para inicializar los objetos que se crean a partir de ella.

### Estructura de una clase en Java

#### Declaración de una clase

```java
public class Coche {
    // Atributos
    // Constructores
    // Métodos
}
```

La palabra reservada `class` permite declarar una clase. Las llaves delimitan su cuerpo. El orden mostrado es una convención de organización del código, no una exigencia del lenguaje.

Una clase pública de nivel superior debe declararse en un fichero cuyo nombre coincida exactamente con el de la clase: `Coche.java`.

#### Convenciones de nomenclatura

| Elemento | Convención | Ejemplo |
|---|---|---|
| Clases | PascalCase | `Coche`, `EmpresaAlquiler` |
| Atributos, métodos, parámetros y variables | camelCase | `enMarcha`, `getVelocidad` |
| Constantes | UPPER_SNAKE_CASE | `NUMERO_RUEDAS` |

### Atributos en Java

#### Declaración de atributos

Los atributos se declaran dentro de la clase, fuera de los métodos y constructores.

```text
[modificadores] tipo nombre [= valorInicial];
```

Los elementos entre corchetes son opcionales.

```java
private String marca;
private int velocidad = 0;
private boolean enMarcha = false;
```

Cada atributo tiene un tipo y un nombre. Opcionalmente puede incluir modificadores y un valor inicial.

#### Modificadores de acceso

Los niveles de acceso determinan desde qué partes del programa se puede acceder a los miembros de una clase:

- **`public` (público):** permite el acceso desde cualquier clase, siempre que la clase que contiene el miembro sea accesible.
- **`private` (privado):** restringe el acceso al ámbito de la propia clase.
- **`protected` (protegido):** permite el acceso desde clases del mismo paquete y desde subclases de otros paquetes, con determinadas restricciones.
- **Acceso de paquete (package-private):** permite el acceso desde clases del mismo paquete. Se aplica cuando no se especifica un modificador de acceso.

Por el momento, declararemos los atributos como `private` y los métodos destinados a interactuar con los objetos como `public`. Estudiaremos estos niveles con mayor profundidad en el capítulo de encapsulación.

#### Valores por defecto

Java asigna automáticamente valores iniciales a los atributos antes de ejecutar sus inicializadores explícitos y constructores.

| Tipo | Valor por defecto |
|---|---|
| `boolean` | `false` |
| `char` | `'\u0000'` |
| `byte`, `short`, `int`, `long` | `0` |
| `float`, `double` | `0.0` |
| Tipos de referencia (`String`, arrays, etc.) | `null` |

!!! warning "Variables locales"
    Las variables locales no reciben automáticamente un valor por defecto. Deben estar inicializadas antes de utilizarse.

#### El modificador `final`

Un atributo declarado como `final` no puede reasignarse después de su inicialización.

```java
private final String matricula;
```

Cada coche puede tener una matrícula diferente. En nuestro modelo, la matrícula se asignará en el constructor y no podrá reasignarse posteriormente.

!!! note "Referencias final"
    Si una variable `final` contiene una referencia, no puede reasignarse a otro objeto, pero el objeto referenciado podría ser modificable.

### Métodos en Java

#### Declaración de métodos

Los métodos implementan las operaciones de una clase. La sintaxis básica de un método concreto es:

```text
[modificadores] tipoRetorno nombreMetodo(parámetros) {
    instrucciones
}
```

| Elemento | Descripción |
|---|---|
| Modificadores | Determinan características como la visibilidad. |
| Tipo de retorno | Indica el tipo del valor devuelto o `void`. |
| Nombre | Identifica la operación. |
| Parámetros | Permiten recibir información. |
| Cuerpo | Contiene las instrucciones de la operación. |

#### Parámetros y argumentos

Un **parámetro** es una variable declarada en la definición de un método. Un **argumento** es el valor o expresión proporcionado al invocarlo.

```java
public void acelerar(int incremento) {
    if (enMarcha && incremento > 0
            && incremento <= Integer.MAX_VALUE - velocidad) {
        velocidad += incremento;
    }
}
```

`incremento` es un parámetro de tipo `int`. Si disponemos de un objeto referenciado por la variable `coche`, podemos invocar el método así:

```java
coche.acelerar(20);
```

El valor `20` es el argumento. En el siguiente capítulo estudiaremos cómo crear objetos e invocar sus métodos.

#### Métodos que no devuelven un valor

Se utiliza `void` cuando un método no devuelve ningún valor.

```java
public void ponerEnMarcha() {
    enMarcha = true;
}
```

Este método modifica el estado del objeto sin devolver un resultado.

#### Métodos que devuelven un valor

```java
public int getVelocidad() {
    return velocidad;
}
```

El tipo de retorno es `int`. La instrucción `return` devuelve el valor de `velocidad`. Un método con un tipo de retorno distinto de `void` debe devolver un valor compatible en todos los caminos que finalicen normalmente.

#### Métodos de consulta y modificación (getters y setters)

Los getters permiten consultar valores y los setters permiten establecerlos de forma controlada.

```java
public String getColor() {
    return color;
}

public void setColor(String color) {
    this.color = color;
}
```

La referencia `this` se explica en el siguiente apartado. Para los atributos booleanos es habitual utilizar nombres como `isEnMarcha()`.

!!! tip "Encapsulación"
    No todos los atributos necesitan un getter y un setter. Por ejemplo, en nuestro modelo no proporcionaremos un setter para la matrícula. Tampoco permitiremos modificar directamente la velocidad mediante un setter: utilizaremos las operaciones `acelerar()` y `frenar()`.

### Constructores

#### Declaración de un constructor

Un constructor inicializa un objeto durante su creación. Tiene el mismo nombre que la clase y no declara tipo de retorno, ni siquiera `void`.

```text
[modificadorAcceso] NombreClase(parámetros) {
    instrucciones de inicialización
}
```

#### Inicialización de los atributos

```java
public Coche(String matricula, String marca, String modelo,
             String color, int potencia) {
    this.matricula = matricula;
    this.marca = marca;
    this.modelo = modelo;
    this.color = color;
    this.potencia = potencia;
    this.velocidad = 0;
    this.enMarcha = false;
}
```

El constructor recibe los datos identificativos del vehículo y establece su estado inicial: parado y con el motor apagado.

#### La referencia `this`

`this` representa una referencia al objeto actual. Puede utilizarse en constructores y métodos de instancia.

En `this.marca = marca;`, `this.marca` identifica el atributo del objeto y `marca` identifica el parámetro. Sin `this`, la instrucción `marca = marca;` asignaría el parámetro a sí mismo.

Cuando no existe ambigüedad, no es obligatorio utilizar `this`.

#### Constructor por defecto

Si no se declara ningún constructor, Java proporciona automáticamente un constructor sin parámetros, denominado **constructor por defecto**.

```java
public class Ejemplo {
    private int numero;
}
```

Si declaramos al menos un constructor, Java deja de proporcionar ese constructor automáticamente.

#### Constructor sin parámetros y constructor parametrizado

Un constructor sin parámetros también puede declararse explícitamente. Un constructor parametrizado recibe datos para inicializar el objeto.

!!! important "No son conceptos equivalentes"
    Un constructor sin parámetros escrito por el programador no es el constructor por defecto generado por Java. En nuestra clase `Coche` exigiremos una matrícula al crear el objeto, por lo que no proporcionaremos un constructor sin parámetros.

### Firma y sobrecarga

#### Firma de un método

La firma de un método permite distinguirlo de otros métodos. En los métodos que estudiaremos en este capítulo está determinada por su nombre y la lista ordenada de tipos de sus parámetros.

| Declaración | Firma |
|---|---|
| `public void acelerar(int incremento)` | `acelerar(int)` |
| `public void frenar(int decremento)` | `frenar(int)` |
| `public void frenar()` | `frenar()` |
| `public int getVelocidad()` | `getVelocidad()` |

El tipo de retorno, los nombres de los parámetros y los modificadores no forman parte de la firma.

#### Firma de un constructor

De forma análoga, distinguimos los constructores de una clase por el número, tipo y orden de sus parámetros.

| Declaración | Firma |
|---|---|
| `public Coche(String matricula, String marca, String modelo, String color, int potencia)` | `Coche(String, String, String, String, int)` |
| `public Coche(String matricula, String marca, String modelo, int potencia)` | `Coche(String, String, String, int)` |

#### Sobrecarga de métodos

La **sobrecarga** permite declarar varios métodos con el mismo nombre y diferentes firmas.

```java
public void frenar(int decremento) {
    if (decremento > 0) {
        velocidad = Math.max(0, velocidad - decremento);
    }
}

public void frenar() {
    velocidad = 0;
}
```

El primer método reduce la velocidad en la cantidad indicada. El segundo detiene el vehículo. El compilador selecciona el método aplicable según los argumentos de la invocación.

!!! warning "Tipo de retorno"
    No podemos sobrecargar un método cambiando únicamente su tipo de retorno o los nombres de sus parámetros.

#### Sobrecarga de constructores

Una clase puede disponer de varios constructores con diferentes firmas. Por ejemplo, podemos permitir que el color se indique explícitamente o utilizar un color predeterminado.

#### Invocación de constructores mediante `this()`

Un constructor puede invocar a otro constructor de la misma clase mediante `this(...)`, evitando duplicar instrucciones de inicialización.

```java
public Coche(String matricula, String marca, String modelo, int potencia) {
    this(matricula, marca, modelo, "blanco", potencia);
}
```

En Java 21, esta invocación debe ser la primera instrucción del constructor. No debe confundirse `this(...)`, que invoca otro constructor, con `this.atributo`, que accede a un miembro del objeto actual.

### Miembros de instancia y miembros de clase

#### El modificador `static`

`static` indica que un miembro pertenece a la clase en lugar de estar asociado a un objeto concreto.

#### Atributos de instancia y atributos de clase

```java
private int velocidad;
private static int totalCoches = 0;
```

Cada coche tiene su propia velocidad. En cambio, existe un único contador `totalCoches` asociado a la clase. Lo incrementaremos en el constructor principal para contabilizar los coches creados, incluso cuando se utilice el constructor que delega mediante `this(...)`.

#### Métodos de instancia y métodos de clase

Los métodos de instancia operan sobre un objeto concreto. Los métodos estáticos pueden invocarse sin crear un objeto.

```java
public static int getTotalCoches() {
    return totalCoches;
}
```

La invocación recomendada es `Coche.getTotalCoches()`.

#### Constantes de clase (`static final`)

```java
private static final int NUMERO_RUEDAS = 4;
```

`static` indica que el atributo pertenece a la clase y `final` impide su reasignación. En este modelo simplificado todos los coches tienen cuatro ruedas.

#### Diferencias entre miembros de instancia y de clase

| Declaración | Pertenece a | ¿Puede reasignarse tras inicializarse? |
|---|---|---|
| `private int velocidad;` | Objeto | Sí |
| `private final String matricula;` | Objeto | No |
| `private static int totalCoches;` | Clase | Sí |
| `private static final int NUMERO_RUEDAS = 4;` | Clase | No |

#### Restricciones de los métodos estáticos

Un método estático no dispone de `this` ni puede acceder directamente a miembros de instancia sin una referencia a un objeto. Sí puede acceder a miembros estáticos y utilizar miembros de instancia mediante una referencia, respetando las reglas de acceso.

### Representación textual de un objeto

#### El método `toString()`

Todas las clases Java heredan directa o indirectamente de `Object` el método `toString()`, que devuelve una representación textual del objeto. Podemos proporcionar una implementación adaptada a nuestra clase.

#### La anotación `@Override`

La anotación `@Override` indica que un método sobrescribe un método heredado y permite al compilador comprobar que la sobrescritura es válida. Estudiaremos este mecanismo en el capítulo de herencia.

### Representación de una clase mediante UML

#### Estructura del diagrama de clases

UML (Unified Modeling Language) permite representar gráficamente el diseño de una clase. El rectángulo de una clase suele dividirse en tres compartimentos: nombre, atributos y operaciones.

#### Representación de atributos y métodos

Los atributos se representan habitualmente como `nombre: Tipo` y las operaciones como `nombre(parámetros): TipoRetorno`.

#### Representación de la visibilidad

| Símbolo | Visibilidad |
|---|---|
| `+` | Pública |
| `-` | Privada |
| `#` | Protegida |
| `~` | De paquete |

#### Representación de miembros estáticos

En UML los miembros estáticos se representan subrayados. Mermaid utiliza el sufijo `$` para identificarlos.

#### Diagrama UML de la clase `Coche`

El siguiente diagrama simplificado representa el diseño de la clase que implementaremos a continuación. Se omiten algunos getters para facilitar su lectura.

```mermaid
classDiagram
    class Coche {
        -String matricula
        -String marca
        -String modelo
        -String color
        -int potencia
        -int velocidad
        -boolean enMarcha
        -int totalCoches$
        -int NUMERO_RUEDAS$
        +Coche(String matricula, String marca, String modelo, String color, int potencia)
        +Coche(String matricula, String marca, String modelo, int potencia)
        +ponerEnMarcha() void
        +parar() void
        +acelerar(int incremento) void
        +frenar(int decremento) void
        +frenar() void
        +pintar(String color) void
        +setColor(String color) void
        +getVelocidad() int
        +isEnMarcha() boolean
        +getTotalCoches() int$
        +getNumeroRuedas() int$
        +toString() String
    }
```

### Implementación completa de la clase `Coche`

#### Código fuente completo

[:material-download: Descargar Coche.java](../descargas/Coche.java){ .md-button .md-button--primary download="Coche.java" }

```java title="Coche.java" linenums="1"
public class Coche {

    // Constantes y atributos de clase
    private static final int NUMERO_RUEDAS = 4;
    private static int totalCoches = 0;

    // Atributos de instancia
    private final String matricula;
    private String marca;
    private String modelo;
    private String color;
    private int potencia;
    private int velocidad;
    private boolean enMarcha;

    // Constructores
    public Coche(String matricula, String marca, String modelo,
                 String color, int potencia) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.potencia = potencia;
        this.velocidad = 0;
        this.enMarcha = false;
        totalCoches++;
    }

    public Coche(String matricula, String marca, String modelo, int potencia) {
        this(matricula, marca, modelo, "blanco", potencia);
    }

    // Métodos de comportamiento
    public void ponerEnMarcha() {
        enMarcha = true;
    }

    public void parar() {
        velocidad = 0;
        enMarcha = false;
    }

    public void acelerar(int incremento) {
        // Evitamos incrementos negativos y desbordamientos de int.
        if (enMarcha && incremento > 0
                && incremento <= Integer.MAX_VALUE - velocidad) {
            velocidad += incremento;
        }
    }

    public void frenar(int decremento) {
        if (decremento > 0) {
            velocidad = Math.max(0, velocidad - decremento);
        }
    }

    public void frenar() {
        velocidad = 0;
    }

    public void pintar(String color) {
        setColor(color);
    }

    // Getters y setters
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

    public void setColor(String color) {
        this.color = color;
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

    // Métodos de clase
    public static int getTotalCoches() {
        return totalCoches;
    }

    public static int getNumeroRuedas() {
        return NUMERO_RUEDAS;
    }

    // Representación textual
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
```

#### Identificación de los componentes de la clase

| Concepto | Ejemplo |
|---|---|
| Atributo de instancia | `velocidad` |
| Atributo de instancia no reasignable | `matricula` |
| Atributo de clase | `totalCoches` |
| Constante de clase | `NUMERO_RUEDAS` |
| Constructores sobrecargados | `Coche(...)` |
| Getter | `getVelocidad()` |
| Setter | `setColor(...)` |
| Método de comportamiento | `acelerar(...)` |
| Métodos sobrecargados | `frenar()` y `frenar(int)` |
| Método de clase | `getTotalCoches()` |
| Método sobrescrito | `toString()` |

#### Buenas prácticas de programación

!!! tip "Mantener un estado coherente"
    Los métodos deben respetar las reglas del modelo. En nuestro ejemplo, un coche no acelera con el motor apagado, su velocidad no puede ser negativa y su matrícula no puede reasignarse.

    Este es un modelo didáctico simplificado: todavía no valida todos los datos del constructor ni comunica mediante excepciones las operaciones rechazadas. Estos mecanismos se estudiarán posteriormente.

En el siguiente capítulo aprenderemos a crear objetos a partir de una clase, almacenar sus referencias en variables e interactuar con ellos mediante la invocación de métodos.

## Resumen del capítulo

- Una clase define la estructura y el comportamiento de sus objetos. Es una unidad de organización del software y un tipo de dato.
- La abstracción selecciona las características y operaciones relevantes para el problema.
- Los atributos de instancia representan información; sus valores determinan el estado del objeto.
- Los métodos implementan operaciones. Los constructores inicializan objetos y no son métodos.
- La firma permite distinguir métodos y constructores; la sobrecarga permite declarar distintas versiones con diferentes listas de tipos de parámetros.
- `this` hace referencia al objeto actual y `this(...)` permite invocar otro constructor de la misma clase.
- `static` identifica miembros de clase; `final` impide reasignar una variable después de su inicialización.

## Actividades

**Actividad 1.** Para un sistema de gestión de un taller, diseña la clase `Moto`. Propón al menos cinco atributos, un constructor y cuatro métodos. Indica la finalidad de cada método.

??? success "Solución orientativa"
    - Atributos: `matricula`, `marca`, `modelo`, `cilindrada`, `kilometraje`.
    - Constructor: `Moto(...)`.
    - Métodos de consulta: `getKilometraje()`, `getMarca()`.
    - Métodos de comportamiento: `registrarRecorrido(int km)`, `cambiarAceite()`.

    Otras propuestas son válidas si seleccionan información y operaciones relevantes para el taller. Para registrar un cambio de aceite de forma persistente, podría añadirse un atributo como `kilometrajeUltimoCambioAceite`.

**Actividad 2.** Compara el modelo de un coche en una aseguradora y en una empresa de alquiler. Identifica dos atributos comunes y dos específicos de cada sistema.

??? success "Solución orientativa"
    - Comunes: `matricula`, `marca` (también podría incluirse `modelo`).
    - Aseguradora: `valorAsegurado`, `historialSiniestros`.
    - Alquiler: `precioPorDia`, `disponible`.

    El ejemplo muestra cómo la abstracción permite construir modelos diferentes de una misma entidad.

**Actividad 3.** Implementa la clase `Bicicleta` con los atributos `marca` y `marchas`, un constructor que reciba ambos valores y los métodos `getMarchas()` y `toString()`.

??? success "Solución"
    ```java title="Bicicleta.java"
    public class Bicicleta {
        private String marca;
        private int marchas;

        public Bicicleta(String marca, int marchas) {
            this.marca = marca;
            this.marchas = marchas;
        }

        public int getMarchas() {
            return marchas;
        }

        @Override
        public String toString() {
            return "Bicicleta{marca=" + marca + ", marchas=" + marchas + "}";
        }
    }
    ```

# ☕ Aprendiendo Java 26 — Desde Cero

<div align="center">

![Java](https://img.shields.io/badge/Java-26-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Estado](https://img.shields.io/badge/Estado-En%20Progreso-blue?style=for-the-badge)
![Nivel](https://img.shields.io/badge/Nivel-Principiante-green?style=for-the-badge)
![Licencia](https://img.shields.io/badge/Licencia-MIT-purple?style=for-the-badge)

**Un recorrido práctico por Java moderno, aprovechando las mejoras de sintaxis de Java 26.**

</div>

---

## 📖 Sobre este Proyecto

Este repositorio es un **cuaderno de aprendizaje interactivo** para dominar Java desde sus fundamentos, adoptando desde el primer día la sintaxis moderna que introduce **Java 26**. En lugar de aprender un Java "viejo" y luego migrar mentalmente, aquí se aprende directamente con las convenciones actuales: código más limpio, más expresivo y menos verboso.

> **¿Por qué Java 26?**
> Java 26 consolida características como `void main()` sin clase envolvente, inferencia de tipos con `var`, la API `IO` para entrada/salida simplificada, y otras mejoras que reducen dramáticamente el código _boilerplate_ — haciendo que Java sea tan accesible para principiantes como Python o JavaScript.

---

## ✨ Lo que Hace Diferente a este Enfoque

| Característica | Java Clásico | Java 26 (este proyecto) |
|---|---|---|
| Punto de entrada | `public static void main(String[] args)` | `void main()` |
| Imprimir en consola | `System.out.println(...)` | `IO.println(...)` |
| Leer del teclado | `new Scanner(System.in).nextLine()` | `IO.readln(...)` |
| Declarar variables | `String nombre = "Java"` | `var nombre = "Java"` |
| Clases obligatorias | Sí, siempre | No, para scripts simples |

---

## 📁 Estructura del Proyecto

```
java/
│
├── 📂 1_basico/                   ← Primer programa: Hello World
│   └── Main.java
│
├── 📂 2_tipos_de_datos/           ← Variables, primitivos, Strings y Arrays
│   ├── A_Datos.java               ← Tipos primitivos y var
│   ├── B_Cadenas.java             ← Métodos de String
│   └── C_Arreglos.java            ← Arrays y operaciones
│
├── 📂 3_in_out/                   ← Entrada y salida de datos con IO
│   └── A_Ingreso.java             ← Lectura de teclado y conversión de tipos
│
├── 📂 ejercicios/                 ← Problemas prácticos aplicados
│   └── A_precioVenta.java         ← Calculadora de precio con impuestos
│
├── 📂 infografias/                ← Recursos visuales de referencia rápida
│
└── README.md                      ← Estás aquí
```

---

## 🗺️ Hoja de Ruta del Aprendizaje

El proyecto sigue una progresión didáctica cuidadosamente ordenada:

### ✅ Módulo 1 — Lo Básico
- [x] `Hello, World!` con la nueva sintaxis de Java 26
- [x] Estructura mínima de un programa: `void main()`
- [x] Uso de `IO.println()` para salida en consola

### ✅ Módulo 2 — Tipos de Datos
- [x] Tipos primitivos: `int`, `float`, `double`, `boolean`, `char`, `byte`, `short`, `long`
- [x] Tipos no primitivos: `String`
- [x] Inferencia de tipos con `var`
- [x] Métodos de `String`: `.length()`, `.toUpperCase()`, `.contains()`, `.replace()`, `.equals()`
- [x] Arrays: declaración, acceso, modificación y propiedad `.length`

### ✅ Módulo 3 — Entrada y Salida de Datos *(en progreso)*
- [x] Lectura de datos con `IO.readln()`
- [x] Conversión de tipos: `Integer.parseInt()`, `Float.parseFloat()`
- [x] Operaciones aritméticas con datos del usuario

### 🔜 Módulo 4 — Control de Flujo *(próximamente)*
- [ ] Condicionales: `if`, `else`, `else if`
- [ ] Switch moderno con expresiones (`switch` como expresión)
- [ ] Operador ternario

### 🔜 Módulo 5 — Bucles *(próximamente)*
- [ ] `for`, `while`, `do-while`
- [ ] `for-each` para colecciones y arrays
- [ ] `break` y `continue`

### 🔜 Módulo 6 — Métodos *(próximamente)*
- [ ] Definición y llamada de métodos
- [ ] Parámetros y valores de retorno
- [ ] Sobrecarga de métodos

### 🔜 Módulo 7 — Programación Orientada a Objetos *(próximamente)*
- [ ] Clases y objetos
- [ ] Constructores
- [ ] Encapsulamiento: getters y setters
- [ ] Herencia y polimorfismo
- [ ] Interfaces

### 🔜 Módulo 8 — Colecciones *(próximamente)*
- [ ] `ArrayList`, `HashMap`, `HashSet`
- [ ] Iteración y manipulación
- [ ] Streams y expresiones lambda

### 🔜 Módulo 9 — Manejo de Errores *(próximamente)*
- [ ] `try-catch-finally`
- [ ] Tipos de excepciones
- [ ] Creación de excepciones personalizadas

---

## 💻 Ejemplos de Código

### Hello World — Sintaxis Java 26

```java
// 1_basico/Main.java
void main() {
    IO.println("Hello, World!");
}
```
> Sin clase, sin `public static`, sin `System.out`. Así de limpio.

---

### Tipos de Datos con `var`

```java
// 2_tipos_de_datos/A_Datos.java
void main() {
    String mensaje = "Hola, mundo!";      // Tipo explícito
    var mensaje2 = "¡Bienvenido a Java!"; // Tipo inferido con var

    IO.println(mensaje);
    IO.println(mensaje2);
}
```

---

### Entrada de Datos con `IO.readln()`

```java
// 3_in_out/A_Ingreso.java
void main() {
    var n1 = IO.readln("Digite el primer número: ");
    var n2 = IO.readln("Digite el segundo número: ");

    var suma = Integer.parseInt(n1) + Integer.parseInt(n2);
    IO.println("La suma de " + n1 + " y " + n2 + " es: " + suma);
}
```

---

### Ejercicio — Calculadora de Precio de Venta

```java
// ejercicios/A_precioVenta.java
void main() {
    var costoProduccion = IO.readln("Ingrese el valor de venta: ");
    var impuestos = Float.parseFloat(costoProduccion) * 18 / 100;
    var precioVenta = Float.parseFloat(costoProduccion) + impuestos;

    IO.println("Boleta de Venta");
    IO.println("======================");
    IO.println("Valor de Venta: $ " + costoProduccion);
    IO.println("Impuestos: $ "      + impuestos);
    IO.println("-----------------------");
    IO.println("Precio de Venta: $ " + precioVenta);
    IO.println("======================");
}
```

---

## 🚀 Cómo Ejecutar los Programas

### Requisitos Previos

- **JDK 26** instalado. Descárgalo desde [adoptium.net](https://adoptium.net/) o [jdk.java.net](https://jdk.java.net/).
- Verificar instalación:
  ```bash
  java --version
  # Debería mostrar: openjdk 26 ...
  ```

### Ejecutar un Archivo Directamente

Java 26 permite ejecutar archivos `.java` sin compilación explícita previa gracias al modo **Source-File Launch**:

```bash
# Desde la raíz del proyecto
java --enable-preview --source 26 1_basico/Main.java
java --enable-preview --source 26 2_tipos_de_datos/A_Datos.java
java --enable-preview --source 26 3_in_out/A_Ingreso.java
java --enable-preview --source 26 ejercicios/A_precioVenta.java
```

> **Nota:** La API `IO` y `void main()` son características de preview. La bandera `--enable-preview` es necesaria hasta que sean características estables en futuras versiones.

### Compilar y Ejecutar (forma tradicional)

```bash
javac --enable-preview --release 26 2_tipos_de_datos/A_Datos.java
java  --enable-preview -cp 2_tipos_de_datos A_Datos
```

---

## 🔑 Conceptos Clave de Java 26

| Concepto | Descripción |
|---|---|
| `void main()` | Punto de entrada sin necesidad de clase ni modificadores |
| `IO.println()` | Reemplaza `System.out.println()` para mayor simplicidad |
| `IO.readln()` | Lee líneas del teclado con prompt integrado, sin Scanner |
| `var` | Inferencia de tipo local — el compilador deduce el tipo |
| `--enable-preview` | Activa características en preview del JDK |

---

## 📚 Recursos Recomendados

| Recurso | Descripción | Enlace |
|---|---|---|
| Documentación Oficial | Java SE 26 API Docs | [docs.oracle.com](https://docs.oracle.com/en/java/javase/) |
| JEP Index | Propuestas de mejora de Java | [openjdk.org/jeps](https://openjdk.org/jeps/) |
| OpenJDK | Descargar JDK 26 | [jdk.java.net/26](https://jdk.java.net/26/) |
| Dev.java | Portal oficial de aprendizaje | [dev.java](https://dev.java/) |

---

## 👤 Autor

**Harold** — Aprendiendo Java desde cero con la potencia de Java 26.

---

<div align="center">

*"El código es poesía. Java 26 la hace más hermosa."*

⭐ Si este repositorio te sirve de referencia, ¡dale una estrella!

</div>

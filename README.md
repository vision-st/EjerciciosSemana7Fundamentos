# Ejemplos Semana 7 - Fundamentos de Programación Backend

Proyecto Java desarrollado en la Semana 7 del curso de Fundamentos de Backend en DUOC UC. Contiene ejemplos prácticos del uso de **arreglos (arrays)** y **colecciones (ArrayList)** en Java.

## Tecnologías

- Java 24
- Maven

## Estructura del proyecto

```
src/main/java/com/semana7/
├── Main.java                    # Punto de entrada de la aplicación
├── Mascota.java                 # Clase modelo con atributos y métodos getter/setter
├── Ejemplos_UsoArreglos.java    # Ejemplos con arreglos estáticos
└── Ejemplos_ArrayList.java      # Ejemplos con ArrayList y listas dinámicas
```

## Contenidos

### Arreglos (`Ejemplos_UsoArreglos.java`)

Demuestra tres formas de crear arreglos en Java:

- **Forma 1** — Declaración e inicialización con tamaño fijo (`new int[5]`)
- **Forma 2** — Inicialización directa con valores literales (`{"lunes","martes",...}`)
- **Forma 3** — Declaración separada de la inicialización (`new double[]{...}`)

Además incluye:
- **Búsqueda secuencial (lineal)** sobre un arreglo de enteros, con conteo de elementos que cumplen una condición
- **Actualización segura** de elementos de un arreglo validando el índice antes de modificar

### Listas Dinámicas (`Ejemplos_ArrayList.java`)

- Uso de `ArrayList` con tipo `String` para gestionar una lista de tareas: agregar, recorrer, eliminar y reasignar
- Uso de `ArrayList` con objetos personalizados (`Mascota`): creación de instancias, inserción en la lista y recorrido con `for` clásico
- Demostración de que `ArrayList` puede contener cualquier tipo de objeto

### Clase Modelo (`Mascota.java`)

Clase POJO que representa una mascota con los atributos:

| Atributo       | Tipo    |
|----------------|---------|
| tipo           | String  |
| nombre         | String  |
| edad           | int     |
| tieneVacunas   | boolean |

Incluye constructores (con y sin parámetros), getters, setters y `toString()`.

## Ejecución

```bash
# Compilar
mvn compile

# Ejecutar
mvn exec:java -Dexec.mainClass="com.semana7.Main"
```

O bien abrir el proyecto en IntelliJ IDEA y ejecutar la clase `Main.java` directamente.

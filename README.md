# LlanquihueTourApp

Aplicación de consola en Java para la agencia de turismo **Llanquihue Tour** (Región de Los Lagos). Carga tours y colaboradores (guías, operadores y proveedores) desde archivos externos, los guarda en colecciones dinámicas y permite recorrerlos, filtrarlos y buscarlos por consola.

Proyecto de la Semana 5 de la asignatura **Desarrollo Orientado a Objetos I** (Duoc UC): *Organización modular y creación de una librería personalizada*.

## Descripción del sistema

- Lee `resources/tours.txt` y carga los tours en un `ArrayList`.
- Lee `resources/colaboradores.csv` y carga los colaboradores en un `ArrayList`.
- Valida cada dato (textos no vacíos, números válidos, RUT con formato correcto) y evita colaboradores con RUT repetido.
- Si una línea del archivo tiene errores, avisa el número de línea y continúa con las demás.
- Muestra por consola el catálogo de tours, filtros por tipo y por cupos, y búsquedas de colaboradores por rol y por RUT.

## Estructura del proyecto

```
LlanquihueTourApp/
├── src/
│   ├── model/
│   │   ├── Tour.java
│   │   ├── Direccion.java
│   │   ├── Persona.java
│   │   └── Colaborador.java
│   ├── data/
│   │   ├── GestorDatos.java
│   │   └── GestorColaboradores.java
│   ├── util/
│   │   └── Validador.java
│   └── ui/
│       └── Main.java
├── resources/
│   ├── tours.txt
│   └── colaboradores.csv
├── dist/
│   └── LlanquihueTourApp.jar
└── README.md
```

## Paquetes y clases

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `Tour` | Tour de la agencia (nombre, tipo, precio, cupos) |
| `model` | `Direccion` | Dirección física (calle, número, comuna, región) |
| `model` | `Persona` | Clase base de las personas; **tiene una** `Direccion` (composición) |
| `model` | `Colaborador` | Hereda de `Persona`; agrega rol (Guía, Operador, Proveedor) y años de experiencia |
| `data` | `GestorDatos` | Lee `tours.txt` y guarda los tours en una lista |
| `data` | `GestorColaboradores` | Lee `colaboradores.csv`, guarda los colaboradores en una lista y permite buscarlos por rol o por RUT |
| `util` | `Validador` | Librería propia con validaciones reutilizables (textos, números, RUT) |
| `ui` | `Main` | Clase principal: ejecuta la carga, los filtros, las búsquedas y la salida por consola |

## Formato de los archivos de datos

Los campos se separan con `;` y sin espacios alrededor.

- `tours.txt`: `nombre;tipo;precio;cupos`
- `colaboradores.csv`: `nombre;apellido;rut;telefono;calle;numero;comuna;region;rol;anosExperiencia`

> La última línea de `colaboradores.csv` tiene un RUT inválido a propósito, para mostrar la validación: el programa avisa el error y sigue cargando el resto.

## Cómo ejecutar

**Requisito:** JDK 17 o superior.

**Desde IntelliJ IDEA**
1. Abrir la carpeta del proyecto.
2. Ejecutar la clase principal `ui.Main` (clic derecho sobre `Main.java` → *Run 'Main.main()'*).

**Desde el `.jar`**

Ejecutar desde la **carpeta raíz del proyecto**, porque el programa busca los archivos en `resources/`:

```
java -jar dist/LlanquihueTourApp.jar
```

## Conceptos aplicados

Encapsulamiento (atributos `private`, getters y setters), constructores, `toString()`, composición (`Persona` → `Direccion`), herencia (`Colaborador` → `Persona`), colecciones genéricas (`List` / `ArrayList`), lectura de archivos con `split(";")`, validaciones con `try-catch`, organización modular en paquetes y empaquetado en `.jar`.

## Autor

Benjamín Rodríguez Rodríguez, Desarrollo Orientado a Objetos I, Duoc UC.
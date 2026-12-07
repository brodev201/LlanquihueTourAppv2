# LlanquihueTourApp

**Repositorio:** https://github.com/brodev201/LlanquihueTourAppv2

Aplicación de consola en Java para la agencia de turismo **Llanquihue Tour** (Región de Los Lagos). Gestiona los servicios turísticos de la agencia, sus tours y su red de colaboradores (guías, operadores y proveedores).

Proyecto de la asignatura **Desarrollo Orientado a Objetos I** (Duoc UC). Esta es la **versión 4.0** del proyecto: incluye lo desarrollado en las Semanas 5 y 6 y la actividad de la **Semana 7**.

## Desarrollo de la Semana 7

Actividad: *Aplicando polimorfismo y colecciones genéricas*.

Lo desarrollado esta semana:

- **`mostrarInformacion()` en la superclase:** `ServicioTuristico` tiene una implementación base que muestra el nombre y la duración.
- **Sobrescritura en las subclases:** `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` sobrescriben `mostrarInformacion()` con `@Override`. Cada una muestra su tipo de servicio, reutiliza la información común con `super.mostrarInformacion()` y agrega su dato propio (paradas, embarcación o lugar histórico).
- **Colección genérica en el gestor:** `GestorServicios` reemplazó los seis atributos sueltos (`ruta1`, `ruta2`, `paseo1`...) y sus seis getters por una sola `List<ServicioTuristico>`. Esa lista mezcla objetos de las tres subclases. `getServicios()` devuelve una copia de la lista para proteger la colección interna, y `agregarServicio(...)` permite sumar un servicio nuevo. Agregar un servicio ya no obliga a modificar el gestor en tres lugares.
- **Polimorfismo en `Main`:** la clase `Main` obtiene la lista con `getServicios()` y la recorre con un solo `for-each`. En cada vuelta llama a `mostrarInformacion()` desde una referencia de tipo `ServicioTuristico`, y cada objeto ejecuta la versión de su propia subclase. No se necesita `instanceof`.

### Jerarquía de clases

```
ServicioTuristico (nombre, duracionHoras, mostrarInformacion())
├── RutaGastronomica  (numeroDeParadas)
├── PaseoLacustre     (tipoEmbarcacion)
└── ExcursionCultural (lugarHistorico)
```

### Clases involucradas en la Semana 7

| Paquete | Clase | Cambio |
|---|---|---|
| `model` | `ServicioTuristico` | Nuevo método `mostrarInformacion()` con la información común |
| `model` | `RutaGastronomica` | Sobrescribe `mostrarInformacion()` y agrega las paradas |
| `model` | `PaseoLacustre` | Sobrescribe `mostrarInformacion()` y agrega la embarcación |
| `model` | `ExcursionCultural` | Sobrescribe `mostrarInformacion()` y agrega el lugar histórico |
| `data` | `GestorServicios` | Guarda los servicios en una `List<ServicioTuristico>`; ofrece `crearServiciosDePrueba()`, `agregarServicio(...)` y `getServicios()` |
| `ui` | `Main` | Recorre la lista con un solo `for-each` y llama a `mostrarInformacion()` |

## Estructura del proyecto

```
LlanquihueTourApp/
├── src/
│   ├── model/
│   │   ├── ServicioTuristico.java
│   │   ├── RutaGastronomica.java
│   │   ├── PaseoLacustre.java
│   │   ├── ExcursionCultural.java
│   │   ├── Tour.java
│   │   ├── Direccion.java
│   │   ├── Persona.java
│   │   └── Colaborador.java
│   ├── data/
│   │   ├── GestorServicios.java
│   │   ├── GestorTours.java
│   │   └── GestorColaboradores.java
│   ├── util/
│   │   └── Validador.java
│   └── ui/
│       ├── Main.java
│       └── MainS5.java
├── resources/
│   ├── tours.txt
│   └── colaboradores.csv
├── dist/
│   └── LlanquihueTourApp.jar
└── README.md
```

## Paquetes y clases (proyecto completo)

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `ServicioTuristico`, `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural` | Jerarquía de servicios turísticos con polimorfismo (Semanas 6 y 7) |
| `model` | `Tour` | Tour de la agencia (nombre, tipo, precio, cupos) |
| `model` | `Direccion` | Dirección física (calle, número, comuna, región) |
| `model` | `Persona` | Clase base de las personas; **tiene una** `Direccion` (composición) |
| `model` | `Colaborador` | Hereda de `Persona`; agrega rol (Guía, Operador, Proveedor) y años de experiencia |
| `data` | `GestorServicios` | Guarda los servicios turísticos en una lista genérica y los entrega como copia |
| `data` | `GestorTours` | Lee `tours.txt`, guarda los tours en una lista y los filtra por tipo y por cupos |
| `data` | `GestorColaboradores` | Lee `colaboradores.csv`, guarda los colaboradores en una lista y los busca por rol o por RUT |
| `util` | `Validador` | Librería propia con validaciones reutilizables (textos, números, RUT) |
| `ui` | `Main` | Ejecución de la Semana 7 (polimorfismo con la lista de servicios) |
| `ui` | `MainS5` | Ejecución de la Semana 5 (tours y colaboradores) |

## Formato de los archivos de datos

Se usan en `MainS5`. Los campos se separan con `;` y sin espacios alrededor.

- `tours.txt`: `nombre;tipo;precio;cupos`
- `colaboradores.csv`: `nombre;apellido;rut;telefono;calle;numero;comuna;region;rol;anosExperiencia`

> La última línea de `colaboradores.csv` tiene un RUT inválido a propósito, para mostrar la validación: el programa avisa el error y sigue cargando el resto.

## Cómo compilar y ejecutar

**Requisito:** JDK 17 o superior.

### Desde la consola (compilar y ejecutar)

Todos los comandos se ejecutan desde la **carpeta raíz del proyecto** (la que contiene `src/` y `resources/`).

1. Compilar. Este comando compila las clases que `Main` y `MainS5` necesitan y deja los `.class` en `out/manual`:

```
javac -encoding UTF-8 -d out/manual -sourcepath src src/ui/Main.java src/ui/MainS5.java
```

2. Ejecutar la clase principal de la Semana 7:

```
java -cp out/manual ui.Main
```

3. Ejecutar la demostración de la Semana 5:

```
java -cp out/manual ui.MainS5
```

### Desde IntelliJ IDEA

1. Abrir la carpeta del proyecto.
2. Clic derecho sobre `src/ui/Main.java` → *Run 'Main.main()'*.
3. Para la Semana 5: clic derecho sobre `src/ui/MainS5.java` → *Run 'MainS5.main()'*.

`MainS5` lee los archivos de `resources/`, por eso debe ejecutarse desde la carpeta raíz del proyecto.

### Salida esperada de `ui.Main`

```
*AGENCIA LLANQUIHUE TOUR*

Total de servicios: 6

Ruta gastronómica
  Nombre: Ruta del Kuchen en Frutillar
  Duración: 4 h
  Paradas: 3

Ruta gastronómica
  Nombre: Curanto en Calbuco
  Duración: 3 h
  Paradas: 2

Paseo lacustre
  Nombre: Paseo Lacustre Lago Llanquihue
  Duración: 2 h
  Embarcación: Lancha

Paseo lacustre
  Nombre: Travesía Lago Todos los Santos
  Duración: 3 h
  Embarcación: Catamarán

Excursión cultural
  Nombre: Excursión Cultural Frutillar
  Duración: 3 h
  Lugar histórico: Museo Colonial Alemán

Excursión cultural
  Nombre: Ruta Patrimonial Puerto Varas
  Duración: 2 h
  Lugar histórico: Iglesia del Sagrado Corazón

```

### Desde el `.jar`

`dist/LlanquihueTourApp.jar` es la versión empaquetada de la Semana 5 y ejecuta la demostración de tours y colaboradores. Desde la carpeta raíz del proyecto:

```
java -jar dist/LlanquihueTourApp.jar
```

## Mejoras acumuladas

- **Versión 3.0:** los filtros de tours se movieron a una clase gestora (`GestorDatos` pasó a llamarse `GestorTours`), simétrica a `GestorColaboradores`. La demostración de la Semana 5 pasó a `MainS5`.
- **Versión 4.0:** `GestorServicios` pasó de seis atributos sueltos a una `List<ServicioTuristico>`, y `Main` recorre la lista con un solo `for-each`.

## Conceptos aplicados

Herencia simple (`extends`), constructores con `super(...)`, sobrescritura de métodos (`@Override`, `toString()` y `mostrarInformacion()`), polimorfismo con referencias de la superclase, encapsulamiento (atributos `private`, getters y setters, copia defensiva de la lista), composición (`Persona` → `Direccion`), colecciones genéricas (`List<ServicioTuristico>` / `ArrayList`), lectura de archivos con `split(";")`, validaciones con `try-catch`, organización modular en paquetes y empaquetado en `.jar`.

## Autor

Benjamín Rodríguez Rodríguez, Desarrollo Orientado a Objetos I, Duoc UC. Versión 4.0.
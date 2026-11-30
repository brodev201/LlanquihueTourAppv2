# LlanquihueTourApp

**Repositorio:** https://github.com/brodev201/LlanquihueTourAppv2

Aplicación de consola en Java para la agencia de turismo **Llanquihue Tour** (Región de Los Lagos). Gestiona los servicios turísticos de la agencia, sus tours y su red de colaboradores (guías, operadores y proveedores).

Proyecto de la asignatura **Desarrollo Orientado a Objetos I** (Duoc UC). Esta es la **versión 3.0** del proyecto: incluye lo desarrollado en la Semana 5 y la actividad de la **Semana 6**.

## Objetivo de la Semana 6

Actividad: *Creando jerarquías de clases con herencia simple*.

Se implementa una **clase base** con los atributos comunes de los servicios turísticos (`ServicioTuristico`: nombre y duración en horas) y **tres subclases** que la extienden con atributos propios. Cada subclase:

- hereda de `ServicioTuristico` con `extends`,
- inicializa los datos comunes con `super(...)` en su constructor,
- sobrescribe `toString()` con `@Override` para mostrar su información completa.

Además, `GestorServicios` crea dos objetos de cada subclase y `Main` los muestra por consola. También se mantiene la composición de la Semana 5 (`Persona` tiene una `Direccion`).

### Jerarquía de clases

```
ServicioTuristico (nombre, duracionHoras)
├── RutaGastronomica  (numeroDeParadas)
├── PaseoLacustre     (tipoEmbarcacion)
└── ExcursionCultural (lugarHistorico)
```

### Clases creadas en la Semana 6

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `ServicioTuristico` | Superclase: nombre y duración en horas, con validaciones y `toString()` |
| `model` | `RutaGastronomica` | Subclase: agrega el número de paradas |
| `model` | `PaseoLacustre` | Subclase: agrega el tipo de embarcación |
| `model` | `ExcursionCultural` | Subclase: agrega el lugar histórico que se visita |
| `data` | `GestorServicios` | Crea 2 objetos de cada subclase (sin colecciones) y los entrega con getters |
| `ui` | `Main` | Clase principal de la Semana 6: llama al gestor y muestra los servicios con `toString()` |

### Mejoras de esta versión

- Los filtros de tours se movieron a una clase gestora: `GestorDatos` pasó a llamarse `GestorTours` y ahora ofrece `filtrarPorTipo` y `filtrarPorTipoConCupos`, igual que `GestorColaboradores` ofrece sus búsquedas. Así ambos gestores quedan simétricos.
- La demostración de la Semana 5 (tours y colaboradores) pasó a la clase `MainS5`.
- Todas las clases usan `@version 3.0`.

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
| `model` | `ServicioTuristico`, `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural` | Jerarquía de servicios turísticos (Semana 6) |
| `model` | `Tour` | Tour de la agencia (nombre, tipo, precio, cupos) |
| `model` | `Direccion` | Dirección física (calle, número, comuna, región) |
| `model` | `Persona` | Clase base de las personas; **tiene una** `Direccion` (composición) |
| `model` | `Colaborador` | Hereda de `Persona`; agrega rol (Guía, Operador, Proveedor) y años de experiencia |
| `data` | `GestorServicios` | Crea los servicios turísticos de prueba |
| `data` | `GestorTours` | Lee `tours.txt`, guarda los tours en una lista y los filtra por tipo y por cupos |
| `data` | `GestorColaboradores` | Lee `colaboradores.csv`, guarda los colaboradores en una lista y los busca por rol o por RUT |
| `util` | `Validador` | Librería propia con validaciones reutilizables (textos, números, RUT) |
| `ui` | `Main` | Ejecución de la Semana 6 (jerarquía de servicios) |
| `ui` | `MainS5` | Ejecución de la Semana 5 (tours y colaboradores) |

## Formato de los archivos de datos

Se usan en `MainS5`. Los campos se separan con `;` y sin espacios alrededor.

- `tours.txt`: `nombre;tipo;precio;cupos`
- `colaboradores.csv`: `nombre;apellido;rut;telefono;calle;numero;comuna;region;rol;anosExperiencia`

> La última línea de `colaboradores.csv` tiene un RUT inválido a propósito, para mostrar la validación: el programa avisa el error y sigue cargando el resto.

## Cómo ejecutar

**Requisito:** JDK 17 o superior.

**Clase principal de la Semana 6 (`ui.Main`), desde IntelliJ IDEA**
1. Abrir la carpeta del proyecto.
2. Clic derecho sobre `src/ui/Main.java` → *Run 'Main.main()'*.

Salida esperada:

```
*AGENCIA LLANQUIHUE TOUR*
-JERARQUÍA DE SERVICIOS TURÍSTICOS-

Rutas gastronómicas:
Ruta gastronómica: Ruta del Kuchen en Frutillar | Duración: 4 h | Paradas: 3
Ruta gastronómica: Curanto en Calbuco | Duración: 3 h | Paradas: 2

Paseos lacustres:
Paseo lacustre: Paseo Lacustre Lago Llanquihue | Duración: 2 h | Embarcación: Lancha
Paseo lacustre: Travesía Lago Todos los Santos | Duración: 3 h | Embarcación: Catamarán

Excursiones culturales:
Excursión cultural: Excursión Cultural Frutillar | Duración: 3 h | Lugar histórico: Museo Colonial Alemán
Excursión cultural: Ruta Patrimonial Puerto Varas | Duración: 2 h | Lugar histórico: Iglesia del Sagrado Corazón

Vistos como ServicioTuristico (cada uno usa su propio toString):
Ruta gastronómica: Ruta del Kuchen en Frutillar | Duración: 4 h | Paradas: 3
Paseo lacustre: Paseo Lacustre Lago Llanquihue | Duración: 2 h | Embarcación: Lancha
Excursión cultural: Excursión Cultural Frutillar | Duración: 3 h | Lugar histórico: Museo Colonial Alemán
```

**Demostración de la Semana 5 (`ui.MainS5`)**

Se ejecuta igual: clic derecho sobre `src/ui/MainS5.java` → *Run 'MainS5.main()'*. Debe ejecutarse desde la carpeta raíz del proyecto, porque lee los archivos de `resources/`.

**Desde el `.jar`**

`dist/LlanquihueTourApp.jar` es la versión empaquetada de la Semana 5 y ejecuta la demostración de tours y colaboradores. Desde la carpeta raíz del proyecto:

```
java -jar dist/LlanquihueTourApp.jar
```

## Conceptos aplicados

Herencia simple (`extends`), constructores con `super(...)`, sobrescritura de métodos (`@Override` y `toString()`), polimorfismo con referencias de la superclase, encapsulamiento (atributos `private`, getters y setters), composición (`Persona` → `Direccion`), colecciones genéricas (`List` / `ArrayList`), lectura de archivos con `split(";")`, validaciones con `try-catch`, organización modular en paquetes y empaquetado en `.jar`.

## Autor

Benjamín Rodríguez Rodríguez, Desarrollo Orientado a Objetos I, Duoc UC. Versión 3.0.
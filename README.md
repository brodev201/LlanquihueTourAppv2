# LlanquihueTourApp

**Repositorio:** https://github.com/brodev201/LlanquihueTourAppv2

Aplicación en Java para la agencia de turismo **Llanquihue Tour** (Región de Los Lagos). Gestiona los servicios turísticos de la agencia y sus recursos (guías turísticos, vehículos y colaboradores externos), y ahora cuenta con una **interfaz gráfica básica** para que el personal administrativo ingrese y visualice registros.

Proyecto de la asignatura **Desarrollo Orientado a Objetos I** (Duoc UC). Esta es la **versión 5.0** del proyecto: incluye lo desarrollado en las Semanas 5, 6 y 7 y la actividad de la **Semana 8**.

## Descripción del sistema actualizado (Semana 8)

Actividad: *Integrando interfaces, polimorfismo y estructuras dinámicas*.

Lo desarrollado esta semana:

- **Interfaz `Registrable`:** define el contrato común `mostrarResumen()`, que devuelve un texto con el resumen de la entidad. Toda clase gestionable de la agencia la implementa.
- **Jerarquía de recursos:** la nueva superclase abstracta `RecursoAgencia` (nombre e identificador) tiene tres subclases: `GuiaTuristico` (idiomas), `Vehiculo` (capacidad de pasajeros) y `ColaboradorExterno` (empresa). Cada una implementa `mostrarResumen()` con su propio mensaje.
- **Servicios turísticos como `Registrable`:** `ServicioTuristico` (ahora **abstracta**) también implementa la interfaz, y sus tres subclases (`RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`) implementan `mostrarResumen()`.
- **Colección genérica con `instanceof`:** `GestorEntidades` guarda en una sola `List<Registrable>` (con `ArrayList`) objetos de siete clases distintas. La recorre con `for-each`: `generarListadoResumenes()` llama a `mostrarResumen()` (polimorfismo) y `generarEstadisticas()` usa `instanceof` para identificar el tipo real de cada objeto y aplicar lógica distinta (suma las horas de los servicios, junta los idiomas de los guías, suma la capacidad de los vehículos y junta las empresas de los colaboradores).
- **Interfaz gráfica (Swing):** `VentanaPrincipal` (`JFrame`) tiene una pestaña con formulario para cada tipo de entidad (guía, vehículo y colaborador externo), un área de resultados y tres botones: *Cargar datos de prueba*, *Mostrar resumen* y *Estadísticas*. Los datos inválidos se informan en un cuadro de mensaje. No hay persistencia: los datos viven mientras la ventana está abierta.
- **Feedback de la actividad anterior aplicado:** `ServicioTuristico` pasó a ser abstracta, se eliminó `MainS5` (su historial queda en Git) y el trabajo se versiona con commits descriptivos desde IntelliJ.

### Jerarquías de clases e interfaz

```
«interface» Registrable  ── mostrarResumen()
│
├── ServicioTuristico (abstracta: nombre, duracionHoras)
│   ├── RutaGastronomica  (numeroDeParadas)
│   ├── PaseoLacustre     (tipoEmbarcacion)
│   └── ExcursionCultural (lugarHistorico)
│
└── RecursoAgencia (abstracta: nombre, identificador)
    ├── GuiaTuristico      (idiomas)
    ├── Vehiculo           (capacidadPasajeros)
    └── ColaboradorExterno (empresa)
```

### Clases e interfaces de la Semana 8

| Paquete | Clase / interfaz | Rol |
|---|---|---|
| `model` | `Registrable` (interfaz) | Contrato común: `mostrarResumen()` |
| `model` | `RecursoAgencia` (abstracta) | Superclase de los recursos: nombre e identificador; implementa `Registrable` |
| `model` | `GuiaTuristico` | Recurso: agrega los idiomas en que atiende |
| `model` | `Vehiculo` | Recurso: agrega la capacidad de pasajeros |
| `model` | `ColaboradorExterno` | Recurso: agrega la empresa a la que pertenece |
| `model` | `ServicioTuristico` (abstracta) | Ahora implementa `Registrable` y no se puede instanciar directamente |
| `model` | `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural` | Implementan `mostrarResumen()` |
| `data` | `GestorEntidades` | `List<Registrable>` con objetos mezclados, recorrido con `for-each` y lógica con `instanceof` |
| `ui` | `VentanaPrincipal` | Interfaz gráfica: formularios, resultados y botones |
| `ui` | `Main` | Clase principal: abre la ventana |

## Estructura del proyecto

```
LlanquihueTourApp/
├── src/
│   ├── model/
│   │   ├── Registrable.java
│   │   ├── RecursoAgencia.java
│   │   ├── GuiaTuristico.java
│   │   ├── Vehiculo.java
│   │   ├── ColaboradorExterno.java
│   │   ├── ServicioTuristico.java
│   │   ├── RutaGastronomica.java
│   │   ├── PaseoLacustre.java
│   │   ├── ExcursionCultural.java
│   │   ├── Tour.java
│   │   ├── Direccion.java
│   │   ├── Persona.java
│   │   └── Colaborador.java
│   ├── data/
│   │   ├── GestorEntidades.java
│   │   ├── GestorServicios.java
│   │   ├── GestorTours.java
│   │   └── GestorColaboradores.java
│   ├── util/
│   │   └── Validador.java
│   └── ui/
│       ├── Main.java
│       └── VentanaPrincipal.java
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
| `model` | `Registrable`, `RecursoAgencia`, `GuiaTuristico`, `Vehiculo`, `ColaboradorExterno` | Interfaz y jerarquía de recursos (Semana 8) |
| `model` | `ServicioTuristico`, `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural` | Jerarquía de servicios turísticos con polimorfismo (Semanas 6, 7 y 8) |
| `model` | `Tour` | Tour de la agencia (nombre, tipo, precio, cupos) |
| `model` | `Direccion` | Dirección física (calle, número, comuna, región) |
| `model` | `Persona` | Clase base de las personas; **tiene una** `Direccion` (composición) |
| `model` | `Colaborador` | Hereda de `Persona`; agrega rol (Guía, Operador, Proveedor) y años de experiencia |
| `data` | `GestorEntidades` | Colección polimórfica de `Registrable` (Semana 8) |
| `data` | `GestorServicios` | Guarda los servicios turísticos en una lista genérica (Semana 7) |
| `data` | `GestorTours` | Lee `tours.txt`, guarda los tours en una lista y los filtra por tipo y por cupos (Semana 5) |
| `data` | `GestorColaboradores` | Lee `colaboradores.csv`, guarda los colaboradores en una lista y los busca por rol o por RUT (Semana 5) |
| `util` | `Validador` | Librería propia con validaciones reutilizables (textos, números, RUT) |
| `ui` | `Main` | Clase principal del sistema: abre la interfaz gráfica |
| `ui` | `VentanaPrincipal` | Interfaz gráfica con formularios y resultados |

> Las clases de la Semana 5 (`Tour`, `Direccion`, `Persona`, `Colaborador`, `GestorTours` y `GestorColaboradores`) y los archivos de `resources/` se conservan en el proyecto, pero la ejecución actual no los utiliza. La demostración de consola de las semanas 5 y 7 se encuentra en el historial de Git.

## Cómo compilar y ejecutar

**Requisito:** JDK 17 o superior, en un equipo con entorno gráfico (la aplicación abre una ventana).

### Desde la consola (compilar y ejecutar)

Todos los comandos se ejecutan desde la **carpeta raíz del proyecto** (la que contiene `src/`).

1. Compilar. Este comando compila la clase principal y todas las clases que necesita, y deja los `.class` en `out/manual`:

```
javac -encoding UTF-8 -d out/manual -sourcepath src src/ui/Main.java
```

2. Ejecutar la clase principal:

```
java -cp out/manual ui.Main
```

### Desde IntelliJ IDEA

1. Abrir la carpeta del proyecto.
2. Clic derecho sobre `src/ui/Main.java` → *Run 'Main.main()'*.

### Uso de la interfaz gráfica

1. Se abre la ventana *Llanquihue Tour - Gestión de entidades*.
2. En las pestañas **Guía turístico**, **Vehículo** y **Colaborador externo**, completar el formulario y presionar el botón *Agregar*. Si algún dato es inválido (campo vacío o capacidad que no es un número entero mayor que 0), aparece un cuadro con el mensaje de error.
3. **Mostrar resumen** lista las entidades registradas, usando `mostrarResumen()` de cada una.
4. **Estadísticas** muestra el total de entidades y un dato específico por tipo.
5. **Cargar datos de prueba** reemplaza la lista por 9 entidades de ejemplo (3 servicios, 2 guías, 2 vehículos y 2 colaboradores externos).

### Salida esperada

Al ejecutar `ui.Main`, la consola muestra:

```
*AGENCIA LLANQUIHUE TOUR*
Abriendo la interfaz gráfica...
```

Al presionar **Cargar datos de prueba**, el área de resultados muestra:

```
1. Ruta gastronómica: Ruta del Kuchen en Frutillar | 4 h | 3 paradas
2. Guía turístico: Dick Grayson | ID: 11111111-1 | Idiomas: Español, Inglés
3. Vehículo: Van Mercedes Sprinter | ID: ABCD-12 | Capacidad: 15 pasajeros
4. Paseo lacustre: Paseo Lacustre Lago Llanquihue | 2 h | Embarcación: Lancha
5. Colaborador externo: Lucius Fox | ID: 22222222-2 | Empresa: Transportes Lago Sur
6. Excursión cultural: Excursión Cultural Frutillar | 3 h | Lugar: Museo Colonial Alemán
7. Guía turístico: Barbara Gordon | ID: 33333333-3 | Idiomas: Español, Francés
8. Vehículo: Minibús Hyundai County | ID: EFGH-34 | Capacidad: 25 pasajeros
9. Colaborador externo: Alfred Pennyworth | ID: 44444444-4 | Empresa: Catering Patagonia
```

Al presionar **Estadísticas**, muestra:

```
Total de entidades: 9
Servicios turísticos: 3 (duración total: 9 h)
Guías turísticos: 2 (idiomas: Español, Inglés / Español, Francés)
Vehículos: 2 (capacidad total: 40 pasajeros)
Colaboradores externos: 2 (empresas: Transportes Lago Sur, Catering Patagonia)
```

### Sobre el `.jar`

`dist/LlanquihueTourApp.jar` es la versión empaquetada de la Semana 5 (demostración de tours y colaboradores) y se conserva solo como referencia histórica; no incluye la interfaz gráfica de la Semana 8.

## Mejoras acumuladas

- **Versión 3.0:** los filtros de tours se movieron a una clase gestora (`GestorDatos` pasó a llamarse `GestorTours`), simétrica a `GestorColaboradores`.
- **Versión 4.0:** `GestorServicios` pasó de seis atributos sueltos a una `List<ServicioTuristico>`, y `Main` recorría la lista con un solo `for-each`.
- **Versión 5.0:** `ServicioTuristico` pasó a ser abstracta, se eliminó `MainS5`, se agregaron la interfaz `Registrable`, la jerarquía de recursos, `GestorEntidades` con `instanceof` y la interfaz gráfica.

## Conceptos aplicados

Interfaces (`Registrable`), clases abstractas (`ServicioTuristico`, `RecursoAgencia`), herencia (`extends`) y constructores con `super(...)`, sobrescritura de métodos (`@Override`), polimorfismo con referencias de la interfaz y de la superclase, colecciones genéricas (`List<Registrable>` / `ArrayList`) recorridas con `for-each`, `instanceof` con conversión de tipo (casting), encapsulamiento (atributos `private`, getters y setters, copia defensiva de la lista), validaciones centralizadas con `try-catch`, interfaz gráfica con Swing (`JFrame`, `JTabbedPane`, `JTextField`, `JTextArea`, `JButton`, `JOptionPane`), organización modular en paquetes (`model`, `data`, `util`, `ui`) y control de versiones con Git.

## Autor

Benjamín Rodríguez Rodríguez, Desarrollo Orientado a Objetos I, Duoc UC. Versión 5.0.
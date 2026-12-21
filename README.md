# LlanquihueTourApp

**Repositorio:** https://github.com/brodev201/LlanquihueTourAppv2

Prototipo modular en Java para la agencia de turismo **Llanquihue Tour** (Región de Los Lagos). Gestiona los servicios turísticos de la agencia y sus recursos (guías turísticos, vehículos y colaboradores externos) desde una interfaz gráfica, cargando los datos desde un archivo de texto, validándolos con excepciones propias y permitiendo buscarlos, filtrarlos y resumirlos.

Proyecto de la asignatura **Desarrollo Orientado a Objetos I** (Duoc UC). Esta es la **versión 6.0**, correspondiente a la **Evaluación Final Transversal**; incluye lo desarrollado en las Semanas 5 a 8.

## Descripción general del sistema

La agencia tenía su información dispersa, sin validación y sin diferenciar tipos de personas y servicios. El prototipo la organiza así:

- **Una interfaz común, `Registrable`**, que obliga a toda entidad gestionable a entregar su resumen con `mostrarResumen()`.
- **Dos jerarquías de clases abstractas** que implementan esa interfaz:
  - `ServicioTuristico` → `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural`.
  - `RecursoAgencia` → `GuiaTuristico`, `Vehiculo`, `ColaboradorExterno`.
- **Una colección polimórfica** (`List<Registrable>`) en `GestorEntidades`, que mezcla las siete clases concretas, con carga desde archivo, búsqueda, filtro y estadísticas con `instanceof`.
- **Validaciones centralizadas** en `Validador`, que lanzan excepciones personalizadas (`DatoInvalidoException` y `RegistroDuplicadoException`).
- **Una interfaz gráfica (Swing)** para ingresar guías, vehículos y colaboradores, cargar el archivo de datos, buscar, filtrar y ver resúmenes y estadísticas.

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
    ├── GuiaTuristico      (idiomas; el identificador es un RUT válido)
    ├── Vehiculo           (capacidadPasajeros; el identificador es la patente)
    └── ColaboradorExterno (empresa; el identificador es un RUT válido)
```

## Resumen de las clases principales y sus funciones

| Paquete | Clase / interfaz | Función |
|---|---|---|
| `model` | `Registrable` (interfaz) | Contrato común: `mostrarResumen()` |
| `model` | `ServicioTuristico` (abstracta) | Datos comunes de los servicios; implementa `Registrable` |
| `model` | `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural` | Servicios concretos; cada uno agrega su dato propio y arma su resumen |
| `model` | `RecursoAgencia` (abstracta) | Nombre e identificador de los recursos; implementa `Registrable` |
| `model` | `GuiaTuristico`, `ColaboradorExterno` | Recursos cuyo identificador debe ser un RUT con formato válido |
| `model` | `Vehiculo` | Recurso cuyo identificador es la patente; agrega la capacidad de pasajeros |
| `model` | `Tour`, `Direccion`, `Persona`, `Colaborador` | Clases de la Semana 5; `Persona` **tiene una** `Direccion` (composición) y `Colaborador` hereda de `Persona` |
| `data` | `GestorEntidades` | Colección `List<Registrable>`: agrega sin duplicados, carga desde archivo, busca por identificador, filtra por tipo, lista resúmenes y calcula estadísticas con `instanceof` |
| `data` | `LectorEntidades` | Clase utilitaria que convierte una línea del archivo `.txt` en el objeto correspondiente |
| `data` | `GestorServicios`, `GestorTours`, `GestorColaboradores` | Gestores de las Semanas 5 a 7 (listas de servicios, tours y colaboradores) |
| `util` | `Validador` | Validaciones reutilizables (texto, números, RUT); lanza `DatoInvalidoException` |
| `exception` | `DatoInvalidoException` | Excepción propia para datos que no cumplen las reglas de validación |
| `exception` | `RegistroDuplicadoException` | Excepción propia para identificadores (RUT o patente) ya registrados |
| `ui` | `Main` | Clase principal: abre la interfaz gráfica |
| `ui` | `VentanaPrincipal` | Interfaz gráfica: formularios, carga de archivo, búsqueda, filtro, resumen y estadísticas |

### Principios de POO aplicados

- **Encapsulamiento:** atributos `private` con getters y setters; la lista interna del gestor se entrega como copia.
- **Constructores y `toString()`** en todas las clases del dominio; los constructores validan usando los setters.
- **Herencia, clases abstractas e interfaz:** dos jerarquías abstractas que implementan `Registrable`.
- **Polimorfismo y `@Override`:** cada clase arma su propio resumen; el gestor los recorre sin conocer el tipo.
- **`instanceof`:** estadísticas, búsqueda por identificador y filtro por tipo.
- **Sobrecarga:** `cargarDesdeArchivo(ruta)` y `cargarDesdeArchivo(ruta, reemplazar)`; `generarListadoResumenes()` y `generarListadoResumenes(lista)`.
- **Composición:** `Persona` contiene una `Direccion`.
- **Excepciones personalizadas** para la validación de datos y de duplicados.

## Estructura del proyecto

```
LlanquihueTourApp/
├── src/
│   ├── model/
│   │   ├── Registrable.java
│   │   ├── ServicioTuristico.java
│   │   ├── RutaGastronomica.java
│   │   ├── PaseoLacustre.java
│   │   ├── ExcursionCultural.java
│   │   ├── RecursoAgencia.java
│   │   ├── GuiaTuristico.java
│   │   ├── Vehiculo.java
│   │   ├── ColaboradorExterno.java
│   │   ├── Tour.java
│   │   ├── Direccion.java
│   │   ├── Persona.java
│   │   └── Colaborador.java
│   ├── data/
│   │   ├── GestorEntidades.java
│   │   ├── LectorEntidades.java
│   │   ├── GestorServicios.java
│   │   ├── GestorTours.java
│   │   └── GestorColaboradores.java
│   ├── util/
│   │   └── Validador.java
│   ├── exception/
│   │   ├── DatoInvalidoException.java
│   │   └── RegistroDuplicadoException.java
│   └── ui/
│       ├── Main.java
│       └── VentanaPrincipal.java
├── resources/
│   ├── entidades.txt
│   ├── tours.txt
│   └── colaboradores.csv
├── dist/
│   └── LlanquihueTourApp.jar
└── README.md
```

## Cómo clonar y ejecutar el proyecto

**Requisito:** JDK 17 o superior, en un equipo con entorno gráfico (la aplicación abre una ventana).

### 1. Clonar el repositorio

```
git clone https://github.com/brodev201/LlanquihueTourAppv2.git
cd LlanquihueTourAppv2
```

### 2. Compilar y ejecutar desde la consola

Los comandos se ejecutan desde la **carpeta raíz del proyecto** (la que contiene `src/` y `resources/`), porque el programa lee `resources/entidades.txt` con una ruta relativa.

Compilar. Este comando compila la clase principal y todas las clases que necesita, y deja los `.class` en `out/manual`:

```
javac -encoding UTF-8 -d out/manual -sourcepath src src/ui/Main.java
```

Ejecutar la clase principal:

```
java -cp out/manual ui.Main
```

### Desde IntelliJ IDEA

1. Abrir la carpeta del proyecto.
2. Clic derecho sobre `src/ui/Main.java` → *Run 'Main.main()'*.

## Uso de la interfaz gráfica

1. Se abre la ventana *Llanquihue Tour - Gestión de entidades*.
2. **Cargar desde archivo:** lee `resources/entidades.txt`. Si ya hay registros, pide confirmación antes de reemplazarlos. Al terminar informa cuántas entidades cargó y cuáles líneas ignoró y por qué.
3. **Pestañas Guía turístico, Vehículo y Colaborador externo:** completar el formulario y presionar *Agregar*. Si un dato es inválido (campo vacío, RUT con formato incorrecto, capacidad que no es un entero mayor que 0) o el identificador ya existe, aparece un cuadro con el mensaje de error.
4. **Buscar por RUT o patente:** muestra el resumen del recurso con ese identificador, o avisa que no existe.
5. **Filtrar:** muestra solo las entidades del tipo elegido en la lista.
6. **Mostrar resumen:** lista todas las entidades con su `mostrarResumen()`.
7. **Estadísticas:** muestra el total y un dato específico de cada tipo, calculado con `instanceof`.

Los datos no se guardan al cerrar la ventana: viven solo mientras está abierta.

### Formato del archivo `resources/entidades.txt`

Una entidad por línea, con 4 datos separados por `;` y sin espacios alrededor:

| Tipo | Formato |
|---|---|
| `RUTA` | `RUTA;nombre;duracionHoras;paradas` |
| `PASEO` | `PASEO;nombre;duracionHoras;embarcacion` |
| `EXCURSION` | `EXCURSION;nombre;duracionHoras;lugarHistorico` |
| `GUIA` | `GUIA;nombre;rut;idiomas` |
| `VEHICULO` | `VEHICULO;descripcion;patente;capacidad` |
| `COLABORADOR` | `COLABORADOR;nombre;rut;empresa` |

> Las últimas tres líneas del archivo son inválidas a propósito, para mostrar la validación: un RUT sin guion, una capacidad que no es un número y un RUT repetido. El programa informa el error de cada una y sigue cargando el resto.

### Salida esperada

Al ejecutar `ui.Main`, la consola muestra:

```
*AGENCIA LLANQUIHUE TOUR*
Abriendo la interfaz gráfica...
```

Al presionar **Cargar desde archivo**, aparece este aviso y el área de resultados lista las 9 entidades válidas:

```
Se cargaron 9 entidades.
Líneas ignoradas:
Línea 10 ignorada: El RUT '99999999' no tiene un formato válido (ej: 12345678-9).
Línea 11 ignorada: El campo 'capacidad' debe ser un número entero.
Línea 12 ignorada: Ya existe un registro con el identificador '11111111-1' (Dick Grayson).
```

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

Al presionar **Estadísticas**:

```
Total de entidades: 9
Servicios turísticos: 3 (duración total: 9 h)
Guías turísticos: 2 (idiomas: Español, Inglés / Español, Francés)
Vehículos: 2 (capacidad total: 40 pasajeros)
Colaboradores externos: 2 (empresas: Transportes Lago Sur, Catering Patagonia)
```

## Evolución del proyecto

- **Versión 3.0:** los filtros de tours se movieron a una clase gestora (`GestorTours`), simétrica a `GestorColaboradores`.
- **Versión 4.0:** `GestorServicios` pasó de seis atributos sueltos a una `List<ServicioTuristico>`.
- **Versión 5.0:** `ServicioTuristico` pasó a ser abstracta, se eliminó la demo de la Semana 5, y se agregaron la interfaz `Registrable`, la jerarquía de recursos, `GestorEntidades` con `instanceof` y la interfaz gráfica.
- **Versión 6.0:** excepciones personalizadas, carga desde `entidades.txt` con `LectorEntidades`, validación de RUT en guías y colaboradores, rechazo de identificadores repetidos, confirmación antes de reemplazar registros, y búsqueda y filtro desde la ventana.

> Las clases de la Semana 5 (`Tour`, `Direccion`, `Persona`, `Colaborador`, `GestorTours` y `GestorColaboradores`), `GestorServicios` (Semana 7) y los archivos `tours.txt` y `colaboradores.csv` se conservan en el proyecto, pero la ejecución actual no los utiliza. `dist/LlanquihueTourApp.jar` es la versión empaquetada de la Semana 5 y se mantiene solo como referencia histórica. Las demos de consola de las semanas 5 y 7 están en el historial de Git.

## Autor

Benjamín Rodríguez Rodríguez, Desarrollo Orientado a Objetos I, Duoc UC. Versión 6.0.
# Role Object: Personas y Roles

- **Autor:** Eduardo Angel Nicolas Pelcastre
- **Asignatura:** Patrones de Diseño / Ingeniería de Software
- **Patrón evaluado:** Role Object (Objeto de rol)
- **Caso de uso:** Asignar roles opcionales (Solicitante, Gestor, Supervisor) a una misma persona mediante objetos de rol
- **Fecha:** Diciembre de 2026

## Problema y Caso de Uso

En el sistema, una misma persona puede ser **solicitante**, **gestor** que atiende casos y **supervisor** que aprueba resoluciones, incluso al mismo tiempo, y esos roles cambian con el tiempo. Modelarlo con herencia (`Gestor extends Persona`) obliga a elegir un solo rol, duplica la identidad y no permite cambiarlos.

**Caso de uso implementado:** `Persona` conserva la identidad común (`id`, `nombre`) y administra roles que implementan la interfaz `Rol`. Cada rol (`Solicitante`, `Gestor`, `Supervisor`) encapsula un comportamiento y un estado específicos. Agregar o quitar un rol no requiere subclases de `Persona`, y una persona puede tener varios roles activos.

## Patrón Aplicado: Role Object

- **Patrón aplicado:** Role Object. Asigna responsabilidades opcionales a una entidad mediante objetos de rol separados.
- **Identidad común:** `Persona` mantiene `id` y `nombre`; es la misma instancia sin importar cuántos roles tenga.
- **Interfaz común:** `Rol` define `nombre()` y `ejecutar(Persona)`.
- **Roles con comportamiento propio:** `Solicitante` (abre solicitudes), `Gestor` (atiende con carga máxima), `Supervisor` (aprueba hasta un límite).
- **Gestión dinámica:** `agregarRol`, `quitarRol`, `tieneRol`, `obtenerRol(Class)` y `ejecutarRoles()`; un mismo tipo de rol no puede duplicarse.

### Roles del patrón

| Rol | Clase |
|---|---|
| Entidad base (Core) | `Persona` |
| Interfaz de rol | `Rol` |
| Roles concretos | `Solicitante`, `Gestor`, `Supervisor` |
| Cliente | `Aplicacion` |

### Ventajas y limitaciones

- **Ventaja:** Una persona combina varios roles a la vez.
- **Ventaja:** Agregar o quitar roles sin subclases.
- **Ventaja:** La identidad se mantiene en un solo objeto.
- **Ventaja:** Cada rol se prueba y evoluciona por separado.
- **Limitación:** Hay que administrar el ciclo de vida y la consulta de roles.
- **Limitación:** Más objetos que una simple herencia.
- **Limitación:** La entidad base y los roles pueden acoplarse (el rol necesita datos de la persona).
- **Limitación:** Reglas de compatibilidad entre roles deben validarse aparte.

## Cómo se Asignan y se Consultan los Roles

- **Asignar:** `ana.agregarRol(new Gestor(2))`; lanza `IllegalStateException` si ya tiene un rol de ese tipo.
- **Consultar:** `ana.tieneRol(Supervisor.class)` y `ana.obtenerRol(Gestor.class)` (devuelve `Optional<Gestor>` para usar la API específica del rol).
- **Operar:** `ana.ejecutarRoles()` invoca `ejecutar(persona)` de cada rol activo en el orden en que se asignaron.
- **Quitar:** `ana.quitarRol(Gestor.class)`; la identidad y los demás roles no cambian.

## Diferencia frente a Strategy

| Aspecto | Role Object | Strategy |
|---|---|---|
| Propósito | Asignar responsabilidades opcionales a una misma entidad (qué papeles desempeña) | Intercambiar algoritmos para una misma tarea (cómo se hace) |
| Cantidad activa | Varios roles al mismo tiempo | Una estrategia a la vez para cada decisión |
| Estado | El rol guarda estado propio (carga del gestor, límite del supervisor) | La estrategia suele ser sin estado y reemplazable |
| Consulta | El cliente pide un rol y usa su API específica | El contexto invoca la estrategia sin que el cliente la consulte |
| Ejemplo aquí | Ana es Solicitante y Supervisor a la vez | Cambiar la forma de calcular una comisión |

## Cumplimiento de los Criterios de Aceptación

| Criterio de aceptación | Dónde se cumple |
|---|---|
| La entidad base conserva su identidad y administra roles que implementan una interfaz común | `Persona` y `Rol`; prueba `probarIdentidadYVariosRoles` |
| Cada rol encapsula un comportamiento; agregar o quitar un rol no exige una subclase | `Solicitante`, `Gestor`, `Supervisor`; prueba `probarAgregarYQuitarSinSubclases` |
| Una ejecución demuestra una entidad con al menos dos roles ejecutando la operación de cada uno | Pasos 2 y 3 de `Aplicacion` |
| README: cómo se asignan y consultan roles y diferencia con Strategy | Secciones de este documento |

## Estructura de Carpetas del Repositorio

```
RoleObject-PersonasYRoles/
├── docs/
│   ├── uml/
│   │   ├── diagrama_clases.svg
│   │   └── diagrama_secuencia.svg
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   ├── salida_ejecucion.txt
│   └── salida_pruebas.txt
├── src/
│   ├── main/
│   │   └── java/
│   │       └── mx/
│   │           └── solicitudes/
│   │               ├── Aplicacion.java
│   │               ├── Gestor.java
│   │               ├── Persona.java
│   │               ├── Rol.java
│   │               ├── Solicitante.java
│   │               └── Supervisor.java
│   └── test/
│       └── java/
│           └── mx/
│               └── solicitudes/
│                   └── PruebasRoleObject.java
├── .gitignore
├── Documentacion_RoleObject-PersonasYRoles.pdf
├── ejecutar.sh
└── README.md
```

## Requisitos e Instrucciones de Ejecución

- **Requisitos:** Java JDK 17 o superior y una terminal de comandos (bash, zsh, PowerShell o CMD). No se usan librerías externas.
- También puede ejecutarse todo con `./ejecutar.sh` (Linux/macOS/Git Bash).

```
# 1. Crear carpeta de salida y compilar clases principales
mkdir -p salida
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java

# 2. Ejecutar la demostración
java -cp salida mx.solicitudes.Aplicacion

# 3. Compilar y ejecutar pruebas
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java src/test/java/mx/solicitudes/PruebasRoleObject.java
java -cp salida mx.solicitudes.PruebasRoleObject
```

En Windows (PowerShell), si los acentos se ven mal, ejecute `java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp salida mx.solicitudes.Aplicacion`. La evidencia de una ejecución real está en `docs/salida_ejecucion.txt` y `docs/salida_pruebas.txt`.

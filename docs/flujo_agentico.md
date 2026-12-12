# Flujo Agéntico de Desarrollo

## Objetivo y Entradas del Flujo

- **Objetivo:** Implementar en Java 17 el patrón Role Object para que una misma persona pueda desempeñar varios roles activos sin crear subclases.
- **Entradas:** Caso de uso y criterios de aceptación de Role Object; proyecto personal: roles de las personas en el sistema de solicitudes.

## Pasos, Agentes, Herramientas y Artefactos Generados

| Paso | Rol / Agente | Herramienta | Archivos generados |
|---|---|---|---|
| 1. Análisis del dominio | Analista | Asistente IA (Claude) | Personas con identidad única que desempeñan varios papeles que cambian con el tiempo |
| 2. Diseño | Arquitecto | Asistente IA (Claude) | Entidad base con mapa de roles por tipo, interfaz `Rol` y tres roles con estado propio |
| 3. Modelado UML | Modelador UML | Generador SVG | `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg` |
| 4. Implementación | Implementador | JDK (javac / java) | 6 archivos en `src/main/java/mx/solicitudes/` |
| 5. Verificación y QA | Agente de Pruebas | JVM | `PruebasRoleObject.java`, `docs/salida_ejecucion.txt`, `docs/salida_pruebas.txt` |
| 6. Documentación | Documentador | Markdown + Python (PDF) | `README.md`, `docs/flujo_agentico.md`, `docs/infografia_patron.pdf` |

## Validación Humana del Flujo de Trabajo Asistido

- [ ] Compilé con javac en JDK 17+ y ejecuté Aplicacion y PruebasRoleObject sin errores.
- [ ] Verifiqué la identidad única, la ejecución de cada rol, el agregar y quitar sin subclases y el rechazo de roles duplicados o nulos.
- [ ] Revisé que los UML (solo .svg en docs/uml/) coinciden con el código.
- [ ] Revisé que la infografía cubre definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.

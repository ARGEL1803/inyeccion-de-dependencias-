# Flujo agéntico de desarrollo

## Objetivo
Implementar de forma estructurada y verificable la Inyección de Dependencias en Java 17 para que un servicio de seguimiento dependa de abstracciones y reciba sus implementaciones desde fuera.

## Entradas
- Descripción del sistema (SRS del proyecto): seguimiento de solicitudes y avisos al solicitante
- Criterios de aceptación: servicio que depende de una abstracción e implementación proporcionada desde fuera del consumidor
- Material de referencia sobre Dependency Injection e Inversión de Dependencias

## Pasos, agentes, herramientas y archivos generados
| Paso | Rol / Agente | Herramienta | Archivos generados |
|---|---|---|---|
| 1. Análisis del dominio | Analista | Asistente IA (Claude) | Dependencias del caso de uso de seguimiento |
| 2. Diseño | Arquitecto | Asistente IA (Claude) | Interfaces RepositorioDeSolicitudes y NotificadorDeSolicitudes; ServicioDeSeguimiento con inyección por constructor |
| 3. Modelado UML | Modelador UML | Generador SVG | docs/uml/diagrama_clases.svg, docs/uml/diagrama_secuencia.svg |
| 4. Implementación | Implementador | JDK (javac / java) | 9 archivos en src/main/java/mx/solicitudes/ |
| 5. Verificación y QA | Agente de Pruebas | JVM | PruebasInyeccion.java, docs/salida_ejecucion.txt, docs/salida_pruebas.txt |
| 6. Documentación | Documentador | Markdown + Python (PDF) | README.md, docs/flujo_agentico.md, docs/infografia_patron.pdf |

## Validación humana
- [ ] Compilé con `javac` en JDK 17+ y ejecuté `Aplicacion` y `PruebasInyeccion` sin errores.
- [ ] Verifiqué que `ServicioDeSeguimiento` no usa `new` sobre sus dependencias y que su constructor solo recibe interfaces.
- [ ] Revisé que los UML (solo `.svg` en `docs/uml/`) coinciden con el código.
- [ ] Revisé que la infografía cubre definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.
- Ajustes realizados por el autor: (completar).

Nota: el código se verificó durante la generación con OpenJDK 21 (modo archivo fuente); la compilación con `javac` queda a validar por el autor.

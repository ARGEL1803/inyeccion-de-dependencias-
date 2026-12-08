# Sistema de Atención y Seguimiento de Solicitudes — Dependency Injection (Inyección de dependencias)

Autor: Eduardo Angel Nicolas Pelcastre · Patrón evaluado: **Dependency Injection**

## 1. Problema y caso de uso
El caso de uso **dar seguimiento a una solicitud** necesita guardar la solicitud y avisar al solicitante cuando cambia de estado. Si `ServicioDeSeguimiento` creara con `new` un repositorio y un notificador concretos, quedaría atado a ellos: cambiar de correo a SMS, o probar el servicio sin enviar mensajes reales, obligaría a modificar el servicio.

**Caso de uso implementado:** `ServicioDeSeguimiento` depende de las abstracciones `RepositorioDeSolicitudes` y `NotificadorDeSolicitudes`, que recibe por el constructor. La implementación concreta (`NotificadorPorCorreo`, `NotificadorPorSms`, `RepositorioEnMemoria`) la elige y entrega `Aplicacion`, que actúa como raíz de composición.

## 2. Patrón aplicado: Dependency Injection
- **Patrón aplicado:** Dependency Injection (Inyección de dependencias). Un objeto recibe desde fuera las dependencias que necesita, en lugar de crearlas.
- **Inyección por constructor:** las dependencias son obligatorias (`Objects.requireNonNull`) y quedan en campos `final`.
- **Dependencia de abstracciones:** el servicio solo conoce interfaces (Principio de Inversión de Dependencias).
- **Raíz de composición:** `Aplicacion` es el único lugar que conoce las clases concretas y ensambla los objetos, sin usar ningún framework.
- **Suposición:** ejecución secuencial; `RepositorioEnMemoria` no es seguro entre hilos y se usa para demostración y pruebas.

### Cómo se relaciona con otros patrones
- **Frente a Factory:** una fábrica crea objetos por orden del consumidor; con DI el consumidor ni siquiera sabe cómo se crean sus dependencias.
- **Frente a Singleton:** un Singleton se obtiene con un acceso global estático (acoplamiento oculto); con DI la dependencia es explícita en el constructor y fácil de sustituir.

### Roles del patrón
| Rol | Clase |
|---|---|
| Consumidor | `ServicioDeSeguimiento` |
| Abstracciones | `RepositorioDeSolicitudes`, `NotificadorDeSolicitudes` |
| Implementaciones | `RepositorioEnMemoria`, `NotificadorPorCorreo`, `NotificadorPorSms` |
| Inyector / raíz de composición | `Aplicacion` (ensambla e inyecta por constructor) |
| Doble de prueba | `NotificadorEspia` (en `PruebasInyeccion`) |

### Ventajas y limitaciones
- **Ventaja:** el servicio se prueba con dobles (`NotificadorEspia`) sin enviar mensajes reales.
- **Ventaja:** cambiar de implementación (correo → SMS) no modifica el servicio; solo cambia el ensamblado en `Aplicacion`.
- **Limitación:** la raíz de composición crece al agregar dependencias; sin framework el ensamblado es manual.
- **Limitación:** más interfaces y clases que una dependencia directa; si solo habrá una implementación, puede ser innecesario.

## 3. Estructura de carpetas
```
InyeccionDependencias-Solicitudes/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   ├── salida_ejecucion.txt
│   ├── salida_pruebas.txt
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    ├── main/
    │   └── java/
    │       └── mx/
    │           └── solicitudes/
    │               ├── EstadoSolicitud.java
    │               ├── Solicitud.java
    │               ├── NotificadorDeSolicitudes.java
    │               ├── RepositorioDeSolicitudes.java
    │               ├── NotificadorPorCorreo.java
    │               ├── NotificadorPorSms.java
    │               ├── RepositorioEnMemoria.java
    │               ├── ServicioDeSeguimiento.java
    │               └── Aplicacion.java
    └── test/
        └── java/
            └── mx/
                └── solicitudes/
                    └── PruebasInyeccion.java
```

## 4. Requisitos e instrucciones de ejecución
**Requisitos:** Java JDK 17 o superior y una terminal (bash, zsh, PowerShell o CMD).

```bash
# 1. Crear carpeta de salida y compilar clases principales
mkdir -p salida
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java

# 2. Ejecutar la demostración
java -cp salida mx.solicitudes.Aplicacion

# 3. Compilar y ejecutar pruebas
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java src/test/java/mx/solicitudes/PruebasInyeccion.java
java -cp salida mx.solicitudes.PruebasInyeccion
```
En PowerShell usa `mkdir salida` y escribe cada comando en una sola línea. Si los acentos se ven mal, ejecuta `chcp 65001`.

## 5. Qué demuestra la ejecución
1. **Inyección por constructor:** el servicio recibe repositorio y notificador y los usa por sus interfaces.
2. **Cambio de implementación:** el mismo servicio funciona con notificación por correo o por SMS, sin modificarlo.
3. **Prueba con doble:** `PruebasInyeccion` inyecta un `NotificadorEspia` y verifica las notificaciones.
4. **Dependencias obligatorias:** el constructor rechaza `null`.

La salida de referencia está en `docs/salida_ejecucion.txt` y `docs/salida_pruebas.txt`.

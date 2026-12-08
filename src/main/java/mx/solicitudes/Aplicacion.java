package mx.solicitudes;

/**
 * RAÍZ DE COMPOSICIÓN. Es el único lugar que conoce las clases concretas: crea las dependencias
 * y las entrega ("inyecta") al servicio. Sin framework: inyección manual por constructor.
 */
public class Aplicacion {

    public static void main(String[] args) {
        System.out.println("=== Atención y Seguimiento de Solicitudes — Demostración Inyección de Dependencias ===");

        System.out.println("\n--- 1. Servicio ensamblado con notificación por CORREO ---");
        RepositorioDeSolicitudes repositorio = new RepositorioEnMemoria();
        ServicioDeSeguimiento servicioCorreo = new ServicioDeSeguimiento(repositorio, new NotificadorPorCorreo());
        servicioCorreo.registrar("SOL-0001", "Ana Torres");
        servicioCorreo.cambiarEstado("SOL-0001", EstadoSolicitud.EN_ATENCION);

        System.out.println("\n--- 2. El MISMO servicio, otra implementación inyectada (SMS) ---");
        ServicioDeSeguimiento servicioSms = new ServicioDeSeguimiento(new RepositorioEnMemoria(), new NotificadorPorSms());
        servicioSms.registrar("SOL-0002", "Luis Pérez");
        servicioSms.cambiarEstado("SOL-0002", EstadoSolicitud.RESUELTA);

        System.out.println("\n--- 3. Folio inexistente ---");
        System.out.println("cambiarEstado(\"SOL-9999\") -> " + servicioCorreo.cambiarEstado("SOL-9999", EstadoSolicitud.RESUELTA)
                + " (sin notificación)");

        System.out.println("\n--- 4. Las dependencias son obligatorias ---");
        try {
            new ServicioDeSeguimiento(null, new NotificadorPorSms());
        } catch (NullPointerException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
        System.out.println("\nEl servicio nunca usó 'new' sobre sus dependencias: las recibió desde fuera.");
    }
}

package mx.solicitudes;

/** IMPLEMENTACIÓN 1: avisa al solicitante por correo electrónico (simulado). */
public class NotificadorPorCorreo implements NotificadorDeSolicitudes {
    @Override
    public void notificar(Solicitud solicitud, String mensaje) {
        System.out.println("   [Correo] Para " + solicitud.getSolicitante() + ": " + mensaje);
    }
}

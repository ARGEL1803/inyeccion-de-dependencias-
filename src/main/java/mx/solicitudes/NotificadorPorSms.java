package mx.solicitudes;

/** IMPLEMENTACIÓN 2: avisa al solicitante por mensaje de texto (simulado). */
public class NotificadorPorSms implements NotificadorDeSolicitudes {
    @Override
    public void notificar(Solicitud solicitud, String mensaje) {
        System.out.println("   [SMS] " + solicitud.getFolio() + ": " + mensaje);
    }
}

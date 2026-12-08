package mx.solicitudes;

/** ABSTRACCIÓN de la que depende el servicio: cualquier forma de avisar al solicitante. */
public interface NotificadorDeSolicitudes {
    void notificar(Solicitud solicitud, String mensaje);
}

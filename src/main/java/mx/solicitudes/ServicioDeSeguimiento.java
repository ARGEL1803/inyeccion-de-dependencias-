package mx.solicitudes;

import java.util.Objects;
import java.util.Optional;

/**
 * CONSUMIDOR. Caso de uso "dar seguimiento a una solicitud". Depende solo de abstracciones
 * (RepositorioDeSolicitudes y NotificadorDeSolicitudes) que recibe por el CONSTRUCTOR (inyección).
 * No usa new para crear sus dependencias ni conoce las clases concretas.
 */
public class ServicioDeSeguimiento {
    private final RepositorioDeSolicitudes repositorio;
    private final NotificadorDeSolicitudes notificador;

    public ServicioDeSeguimiento(RepositorioDeSolicitudes repositorio, NotificadorDeSolicitudes notificador) {
        this.repositorio = Objects.requireNonNull(repositorio, "El repositorio es obligatorio");
        this.notificador = Objects.requireNonNull(notificador, "El notificador es obligatorio");
    }

    public Solicitud registrar(String folio, String solicitante) {
        Solicitud solicitud = new Solicitud(folio, solicitante);
        repositorio.guardar(solicitud);
        notificador.notificar(solicitud, "Su solicitud " + folio + " fue registrada.");
        return solicitud;
    }

    /** Cambia el estado y avisa al solicitante. Devuelve false si el folio no existe. */
    public boolean cambiarEstado(String folio, EstadoSolicitud nuevoEstado) {
        Optional<Solicitud> encontrada = repositorio.buscarPorFolio(folio);
        if (encontrada.isEmpty()) {
            return false;
        }
        Solicitud solicitud = encontrada.get();
        solicitud.setEstado(nuevoEstado);
        repositorio.guardar(solicitud);
        notificador.notificar(solicitud, "Su solicitud " + folio + " ahora está en estado " + nuevoEstado + ".");
        return true;
    }
}

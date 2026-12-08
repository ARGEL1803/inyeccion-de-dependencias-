package mx.solicitudes;

import java.util.Optional;

/** ABSTRACCIÓN de la que depende el servicio: cualquier forma de guardar y buscar solicitudes. */
public interface RepositorioDeSolicitudes {
    void guardar(Solicitud solicitud);

    Optional<Solicitud> buscarPorFolio(String folio);
}

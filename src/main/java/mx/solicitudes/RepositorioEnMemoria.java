package mx.solicitudes;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** IMPLEMENTACIÓN del repositorio: guarda las solicitudes en un mapa en memoria. */
public class RepositorioEnMemoria implements RepositorioDeSolicitudes {
    private final Map<String, Solicitud> solicitudes = new HashMap<>();

    @Override
    public void guardar(Solicitud solicitud) {
        solicitudes.put(solicitud.getFolio(), solicitud);
    }

    @Override
    public Optional<Solicitud> buscarPorFolio(String folio) {
        return Optional.ofNullable(solicitudes.get(folio));
    }
}

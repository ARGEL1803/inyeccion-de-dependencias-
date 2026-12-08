package mx.solicitudes;

/** Solicitud ciudadana. Su estado cambia durante la atención. */
public class Solicitud {
    private final String folio;
    private final String solicitante;
    private EstadoSolicitud estado = EstadoSolicitud.REGISTRADA;

    public Solicitud(String folio, String solicitante) {
        this.folio = folio;
        this.solicitante = solicitante;
    }

    public String getFolio() { return folio; }
    public String getSolicitante() { return solicitante; }
    public EstadoSolicitud getEstado() { return estado; }
    public void setEstado(EstadoSolicitud estado) { this.estado = estado; }

    @Override
    public String toString() {
        return folio + " (" + solicitante + ") -> " + estado;
    }
}

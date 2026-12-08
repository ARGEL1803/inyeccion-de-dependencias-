package mx.solicitudes;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

/** Pruebas de comprobación de la Inyección de Dependencias (sin dependencias externas). */
public class PruebasInyeccion {

    /** Doble de prueba: implementa la abstracción y registra lo que el servicio le pide notificar. */
    static class NotificadorEspia implements NotificadorDeSolicitudes {
        final List<String> mensajes = new ArrayList<>();

        @Override
        public void notificar(Solicitud solicitud, String mensaje) {
            mensajes.add(solicitud.getFolio() + ": " + mensaje);
        }
    }

    public static void main(String[] args) {
        PrintStream original = System.out;
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
        try {
            probarServicioConDobleDePrueba();
            probarFolioInexistenteNoNotifica();
            probarCambioDeImplementacionSinTocarElServicio();
            probarDependenciasObligatorias();
            probarServicioDependeDeInterfaces();
        } finally {
            System.setOut(original);
        }
        System.out.println("OK: Todas las pruebas de Inyección de Dependencias pasaron correctamente.");
    }

    private static void probarServicioConDobleDePrueba() {
        NotificadorEspia espia = new NotificadorEspia();
        RepositorioDeSolicitudes repositorio = new RepositorioEnMemoria();
        ServicioDeSeguimiento servicio = new ServicioDeSeguimiento(repositorio, espia);
        servicio.registrar("SOL-1", "Ana");
        comprobar(servicio.cambiarEstado("SOL-1", EstadoSolicitud.EN_ATENCION), "No se cambió el estado");
        comprobar(repositorio.buscarPorFolio("SOL-1").get().getEstado() == EstadoSolicitud.EN_ATENCION, "El repositorio no refleja el estado");
        comprobar(espia.mensajes.size() == 2, "Se esperaban 2 notificaciones y hubo " + espia.mensajes.size());
        comprobar(espia.mensajes.get(1).contains("EN_ATENCION"), "La notificación no menciona el nuevo estado");
    }

    private static void probarFolioInexistenteNoNotifica() {
        NotificadorEspia espia = new NotificadorEspia();
        ServicioDeSeguimiento servicio = new ServicioDeSeguimiento(new RepositorioEnMemoria(), espia);
        comprobar(!servicio.cambiarEstado("NO-EXISTE", EstadoSolicitud.RESUELTA), "Cambió el estado de un folio inexistente");
        comprobar(espia.mensajes.isEmpty(), "Notificó por un folio inexistente");
    }

    private static void probarCambioDeImplementacionSinTocarElServicio() {
        ServicioDeSeguimiento conCorreo = new ServicioDeSeguimiento(new RepositorioEnMemoria(), new NotificadorPorCorreo());
        ServicioDeSeguimiento conSms = new ServicioDeSeguimiento(new RepositorioEnMemoria(), new NotificadorPorSms());
        comprobar(conCorreo.registrar("A", "X").getEstado() == EstadoSolicitud.REGISTRADA, "Falló con correo");
        comprobar(conSms.registrar("B", "Y").getEstado() == EstadoSolicitud.REGISTRADA, "Falló con SMS");
    }

    private static void probarDependenciasObligatorias() {
        boolean a = false, b = false;
        try { new ServicioDeSeguimiento(null, new NotificadorEspia()); } catch (NullPointerException e) { a = true; }
        try { new ServicioDeSeguimiento(new RepositorioEnMemoria(), null); } catch (NullPointerException e) { b = true; }
        comprobar(a && b, "El servicio aceptó dependencias nulas");
    }

    private static void probarServicioDependeDeInterfaces() {
        Class<?>[] parametros = ServicioDeSeguimiento.class.getConstructors()[0].getParameterTypes();
        for (Class<?> tipo : parametros) {
            comprobar(tipo.isInterface(), "El constructor depende de una clase concreta: " + tipo.getSimpleName());
        }
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}

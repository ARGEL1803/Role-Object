package mx.solicitudes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** ROL: persona que presenta solicitudes. Su comportamiento y estado son propios del rol. */
public class Solicitante implements Rol {
    private final List<String> folios = new ArrayList<>();

    public String abrirSolicitud(String asunto) {
        String folio = "S-" + (100 + folios.size() + 1);
        folios.add(folio);
        return folio + " (" + asunto + ")";
    }

    public List<String> folios() { return Collections.unmodifiableList(folios); }

    @Override public String nombre() { return "Solicitante"; }

    @Override
    public String ejecutar(Persona p) {
        return p.nombre() + " como Solicitante tiene " + folios.size() + " solicitud(es) abierta(s)";
    }
}

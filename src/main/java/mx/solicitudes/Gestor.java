package mx.solicitudes;

/** ROL: persona que atiende solicitudes, con un límite de carga de trabajo. */
public class Gestor implements Rol {
    private final int cargaMaxima;
    private int asignadas;

    public Gestor(int cargaMaxima) { this.cargaMaxima = cargaMaxima; }

    public boolean asignar(String folio) {
        if (asignadas >= cargaMaxima) return false;
        asignadas++;
        return true;
    }

    public int asignadas() { return asignadas; }

    @Override public String nombre() { return "Gestor"; }

    @Override
    public String ejecutar(Persona p) {
        return p.nombre() + " como Gestor atiende " + asignadas + " de " + cargaMaxima + " casos posibles";
    }
}

package mx.solicitudes;

/** ROL: persona que autoriza resoluciones hasta un monto máximo. */
public class Supervisor implements Rol {
    private final double limiteDeAprobacion;

    public Supervisor(double limiteDeAprobacion) { this.limiteDeAprobacion = limiteDeAprobacion; }

    public boolean aprobar(String folio, double monto) { return monto <= limiteDeAprobacion; }

    @Override public String nombre() { return "Supervisor"; }

    @Override
    public String ejecutar(Persona p) {
        return p.nombre() + " como Supervisor aprueba montos de hasta $" + (int) limiteDeAprobacion;
    }
}

package mx.solicitudes;

/** Interfaz común de todos los roles que puede desempeñar una persona. */
public interface Rol {
    String nombre();
    String ejecutar(Persona persona);
}

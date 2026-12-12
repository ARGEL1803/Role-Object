package mx.solicitudes;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * ENTIDAD BASE (Core). Conserva la identidad común (id y nombre) y administra sus roles activos.
 * Agregar o quitar un rol no requiere crear subclases de Persona.
 */
public class Persona {
    private final int id;
    private final String nombre;
    private final Map<Class<? extends Rol>, Rol> roles = new LinkedHashMap<>();

    public Persona(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int id() { return id; }
    public String nombre() { return nombre; }

    public void agregarRol(Rol rol) {
        if (rol == null) throw new IllegalArgumentException("El rol no puede ser nulo");
        if (roles.containsKey(rol.getClass())) {
            throw new IllegalStateException(nombre + " ya tiene el rol " + rol.nombre());
        }
        roles.put(rol.getClass(), rol);
    }

    public boolean quitarRol(Class<? extends Rol> tipo) { return roles.remove(tipo) != null; }

    public boolean tieneRol(Class<? extends Rol> tipo) { return roles.containsKey(tipo); }

    public <T extends Rol> Optional<T> obtenerRol(Class<T> tipo) {
        return Optional.ofNullable(roles.get(tipo)).map(tipo::cast);
    }

    public List<String> nombresDeRoles() {
        List<String> nombres = new ArrayList<>();
        for (Rol r : roles.values()) nombres.add(r.nombre());
        return nombres;
    }

    /** Ejecuta la operación de cada rol activo, en el orden en que se asignaron. */
    public List<String> ejecutarRoles() {
        List<String> resultados = new ArrayList<>();
        for (Rol r : roles.values()) resultados.add(r.ejecutar(this));
        return resultados;
    }
}

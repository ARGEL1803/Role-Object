package mx.solicitudes;

import java.util.List;

/** Pruebas de comprobación del Role Object (sin dependencias externas). */
public class PruebasRoleObject {
    public static void main(String[] args) {
        probarIdentidadYVariosRoles();
        probarCadaRolEjecutaSuComportamiento();
        probarAgregarYQuitarSinSubclases();
        probarRolDuplicadoYNulo();
        probarConsultaDeRoles();
        System.out.println("OK: Todas las pruebas de Role Object pasaron correctamente.");
    }

    private static void probarIdentidadYVariosRoles() {
        Persona p = new Persona(1, "Ana");
        p.agregarRol(new Solicitante());
        p.agregarRol(new Gestor(1));
        comprobar(p.nombresDeRoles().equals(List.of("Solicitante", "Gestor")), "Debe tener dos roles activos");
        comprobar(p.id() == 1 && p.nombre().equals("Ana"), "La identidad debe conservarse");
    }

    private static void probarCadaRolEjecutaSuComportamiento() {
        Persona p = new Persona(1, "Ana");
        p.agregarRol(new Solicitante());
        p.agregarRol(new Gestor(1));
        p.agregarRol(new Supervisor(100));
        p.obtenerRol(Solicitante.class).get().abrirSolicitud("x");
        Gestor g = p.obtenerRol(Gestor.class).get();
        comprobar(g.asignar("S-1") && !g.asignar("S-2"), "El rol Gestor debe respetar su carga máxima");
        Supervisor s = p.obtenerRol(Supervisor.class).get();
        comprobar(s.aprobar("S-1", 100) && !s.aprobar("S-1", 101), "El rol Supervisor debe respetar su límite");
        List<String> r = p.ejecutarRoles();
        comprobar(r.get(0).equals("Ana como Solicitante tiene 1 solicitud(es) abierta(s)"), "Salida Solicitante: " + r.get(0));
        comprobar(r.get(1).equals("Ana como Gestor atiende 1 de 1 casos posibles"), "Salida Gestor: " + r.get(1));
        comprobar(r.get(2).equals("Ana como Supervisor aprueba montos de hasta $100"), "Salida Supervisor: " + r.get(2));
    }

    private static void probarAgregarYQuitarSinSubclases() {
        Persona p = new Persona(1, "Ana");
        p.agregarRol(new Gestor(1));
        comprobar(p.getClass() == Persona.class, "La entidad no debe subclasificarse por rol");
        comprobar(p.quitarRol(Gestor.class) && !p.tieneRol(Gestor.class), "No se quitó el rol");
        comprobar(!p.quitarRol(Gestor.class), "Quitar un rol ausente debe devolver false");
        comprobar(p.ejecutarRoles().isEmpty(), "Sin roles no hay operaciones");
    }

    private static void probarRolDuplicadoYNulo() {
        Persona p = new Persona(1, "Ana");
        p.agregarRol(new Gestor(1));
        int rechazos = 0;
        try { p.agregarRol(new Gestor(2)); } catch (IllegalStateException e) { rechazos++; }
        try { p.agregarRol(null); } catch (IllegalArgumentException e) { rechazos++; }
        comprobar(rechazos == 2, "Rol duplicado o nulo aceptado");
    }

    private static void probarConsultaDeRoles() {
        Persona p = new Persona(1, "Ana");
        comprobar(p.obtenerRol(Supervisor.class).isEmpty() && !p.tieneRol(Supervisor.class), "Rol inexistente");
        p.agregarRol(new Supervisor(10));
        comprobar(p.obtenerRol(Supervisor.class).isPresent() && p.tieneRol(Supervisor.class), "Rol existente");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}

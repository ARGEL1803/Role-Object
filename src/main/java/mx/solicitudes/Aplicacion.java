package mx.solicitudes;

/** Demostración: una misma persona con varios roles activos; roles que se agregan y se quitan. */
public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("=== Personas y roles — Demostración Role Object ===");
        Persona ana = new Persona(1, "Ana Torres");

        System.out.println("\n--- 1. Ana comienza como Solicitante ---");
        ana.agregarRol(new Solicitante());
        ana.obtenerRol(Solicitante.class).ifPresent(s ->
                System.out.println("Abre: " + s.abrirSolicitud("Cambio de domicilio")));
        System.out.println("Roles activos: " + ana.nombresDeRoles());

        System.out.println("\n--- 2. Ana suma los roles Gestor y Supervisor (misma identidad, mismo objeto) ---");
        ana.agregarRol(new Gestor(2));
        ana.agregarRol(new Supervisor(5000));
        Gestor gestor = ana.obtenerRol(Gestor.class).orElseThrow();
        System.out.println("Asigna S-101: " + gestor.asignar("S-101") + " | Asigna S-102: " + gestor.asignar("S-102")
                + " | Asigna S-103 (excede la carga): " + gestor.asignar("S-103"));
        Supervisor sup = ana.obtenerRol(Supervisor.class).orElseThrow();
        System.out.println("Aprueba $3000: " + sup.aprobar("S-101", 3000) + " | Aprueba $9000: " + sup.aprobar("S-101", 9000));

        System.out.println("\n--- 3. Se ejecuta la operación de cada rol activo ---");
        ana.ejecutarRoles().forEach(r -> System.out.println("  " + r));

        System.out.println("\n--- 4. Quitar el rol Gestor (sin crear ni cambiar clases) ---");
        System.out.println("Se quitó Gestor: " + ana.quitarRol(Gestor.class) + " | Roles activos: " + ana.nombresDeRoles());
        System.out.println("¿Sigue siendo la misma persona? id=" + ana.id() + ", nombre=" + ana.nombre());

        System.out.println("\n--- 5. Otra persona con un solo rol y un rol duplicado rechazado ---");
        Persona luis = new Persona(2, "Luis Pérez");
        luis.agregarRol(new Gestor(5));
        System.out.println("Luis: " + luis.nombresDeRoles() + " | ¿es Supervisor? " + luis.tieneRol(Supervisor.class));
        try {
            luis.agregarRol(new Gestor(1));
        } catch (IllegalStateException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
}

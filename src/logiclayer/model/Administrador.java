package logiclayer.model;

import java.util.UUID;

/**
 * Administrador del sistema. Puede crear/modificar conciertos,
 * definir sectores, bloquear tickets, administrar merchandising,
 * estacionamientos y transportes.
 */
public class Administrador extends Usuario {

    public Administrador(UUID idUsuario, String nombre, String apellido, String email, String documento) {
        super(idUsuario, nombre, apellido, email, documento);
    }

    @Override
    public String rol() {
        return "Administrador";
    }

    @Override
    public String resumen() {
        return rol() + ": " + getNombre() + " " + getApellido();
    }
}


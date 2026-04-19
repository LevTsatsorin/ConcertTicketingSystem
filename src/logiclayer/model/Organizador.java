package logiclayer.model;

import java.util.UUID;

/**
 * Organizador del evento. Puede crear/modificar conciertos
 * y administrar información del evento.
 */
public class Organizador extends Usuario {

    public Organizador(UUID idUsuario, String nombre, String apellido, String email, String documento) {
        super(idUsuario, nombre, apellido, email, documento);
    }

    @Override
    public String rol() {
        return "Organizador";
    }

    @Override
    public String resumen() {
        return rol() + ": " + getNombre() + " " + getApellido();
    }
}


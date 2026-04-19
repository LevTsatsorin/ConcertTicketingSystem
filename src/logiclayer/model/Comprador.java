package logiclayer.model;

import java.util.UUID;

/**
 * Comprador de tickets. Puede visualizar conciertos,
 * comprar tickets, merchandising, reservar transporte
 * y estacionamiento.
 */
public class Comprador extends Usuario {

    public Comprador(UUID idUsuario, String nombre, String apellido, String email, String documento) {
        super(idUsuario, nombre, apellido, email, documento);
    }

    @Override
    public String rol() {
        return "Comprador";
    }

    @Override
    public String resumen() {
        return rol() + ": " + getNombre() + " " + getApellido();
    }
}


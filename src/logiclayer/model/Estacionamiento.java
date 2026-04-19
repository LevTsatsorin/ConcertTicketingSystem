package logiclayer.model;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Estacionamiento disponible para un concierto.
 */
public class Estacionamiento {

    private final UUID idEstacionamiento;
    private final UUID idConcierto;
    private final String ubicacion;
    private final int capacidad;
    private final BigDecimal precio;

    public Estacionamiento(UUID idEstacionamiento, UUID idConcierto, String ubicacion,
                           int capacidad, BigDecimal precio) {
        this.idEstacionamiento = idEstacionamiento;
        this.idConcierto = idConcierto;
        this.ubicacion = ubicacion;
        this.capacidad = capacidad;
        this.precio = precio;
    }

    public UUID getIdEstacionamiento() {
        return idEstacionamiento;
    }

    public UUID getIdConcierto() {
        return idConcierto;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }
}


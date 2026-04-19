package logiclayer.model;

import logiclayer.enums.TipoSector;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Sector dentro de un concierto (VIP, Platea, Campo, etc.).
 * Cada sector tiene capacidad y precio propios.
 */
public class Sector {

    private final UUID idSector;
    private final UUID idConcierto;
    private final TipoSector tipo;
    private final String nombre;
    private final int capacidad;
    private final BigDecimal precio;

    public Sector(UUID idSector, UUID idConcierto, TipoSector tipo, String nombre,
                  int capacidad, BigDecimal precio) {
        this.idSector = idSector;
        this.idConcierto = idConcierto;
        this.tipo = tipo;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.precio = precio;
    }

    public UUID getIdSector() {
        return idSector;
    }

    public UUID getIdConcierto() {
        return idConcierto;
    }

    public TipoSector getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }
}


package logiclayer.model;

import logiclayer.enums.EstadoTicket;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Ticket digital para un concierto.
 * Contiene código QR/barras, precio y estado.
 */
public class Ticket {

    private final UUID idTicket;
    private final UUID idConcierto;
    private final UUID idSector;
    private final String codigo;
    private final BigDecimal precio;
    private final EstadoTicket estado;

    public Ticket(UUID idTicket, UUID idConcierto, UUID idSector, String codigo,
                  BigDecimal precio, EstadoTicket estado) {
        this.idTicket = idTicket;
        this.idConcierto = idConcierto;
        this.idSector = idSector;
        this.codigo = codigo;
        this.precio = precio;
        this.estado = estado;
    }

    public UUID getIdTicket() {
        return idTicket;
    }

    public UUID getIdConcierto() {
        return idConcierto;
    }

    public UUID getIdSector() {
        return idSector;
    }

    public String getCodigo() {
        return codigo;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public EstadoTicket getEstado() {
        return estado;
    }
}


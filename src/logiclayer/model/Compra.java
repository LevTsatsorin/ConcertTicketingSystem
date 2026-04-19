package logiclayer.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Representa una compra realizada por un comprador.
 * Una compra puede contener de 1 a 6 tickets.
 */
public class Compra {

    private final UUID idCompra;
    private final UUID idComprador;
    private final UUID idConcierto;
    private final LocalDate fecha;
    private final BigDecimal total;

    public Compra(UUID idCompra, UUID idComprador, UUID idConcierto, LocalDate fecha, BigDecimal total) {
        this.idCompra = idCompra;
        this.idComprador = idComprador;
        this.idConcierto = idConcierto;
        this.fecha = fecha;
        this.total = total;
    }

    public UUID getIdCompra() {
        return idCompra;
    }

    public UUID getIdComprador() {
        return idComprador;
    }

    public UUID getIdConcierto() {
        return idConcierto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }
}


package logiclayer.model;

import logiclayer.enums.MetodoPago;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Representa el pago asociado a una compra.
 */
public class Pago {

    private final UUID idPago;
    private final UUID idCompra;
    private final MetodoPago metodo;
    private final BigDecimal monto;

    public Pago(UUID idPago, UUID idCompra, MetodoPago metodo, BigDecimal monto) {
        this.idPago = idPago;
        this.idCompra = idCompra;
        this.metodo = metodo;
        this.monto = monto;
    }

    public UUID getIdPago() {
        return idPago;
    }

    public UUID getIdCompra() {
        return idCompra;
    }

    public MetodoPago getMetodo() {
        return metodo;
    }

    public BigDecimal getMonto() {
        return monto;
    }
}


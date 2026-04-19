package logiclayer.model;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Producto de merchandising asociado a un concierto.
 */
public class Merchandising {

    private final UUID idMerchandising;
    private final UUID idConcierto;
    private final String nombre;
    private final BigDecimal precio;
    private final int stock;

    public Merchandising(UUID idMerchandising, UUID idConcierto, String nombre,
                         BigDecimal precio, int stock) {
        this.idMerchandising = idMerchandising;
        this.idConcierto = idConcierto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public UUID getIdMerchandising() {
        return idMerchandising;
    }

    public UUID getIdConcierto() {
        return idConcierto;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }
}


package logiclayer.enums;

/**
 * Estados posibles de un ticket.
 */
public enum EstadoTicket {
    DISPONIBLE("Disponible"),
    VENDIDO("Vendido"),
    BLOQUEADO("Bloqueado"),
    USADO("Usado");

    private final String descripcion;

    EstadoTicket(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}


package logiclayer.enums;

/**
 * Tipos de sector disponibles en un concierto.
 */
public enum TipoSector {
    VIP("VIP"),
    PLATEA("Platea"),
    CAMPO("Campo"),
    PREFERENCIAL("Preferencial");

    private final String descripcion;

    TipoSector(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}


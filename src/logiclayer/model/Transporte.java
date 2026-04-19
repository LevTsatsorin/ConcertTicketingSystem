package logiclayer.model;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Transporte disponible para un concierto.
 * Ejemplo: camionetas desde Obelisco.
 */
public class Transporte {

    private final UUID idTransporte;
    private final UUID idConcierto;
    private final String tipo;
    private final String puntoSalida;
    private final String horario;
    private final int capacidad;
    private final BigDecimal costo;

    public Transporte(UUID idTransporte, UUID idConcierto, String tipo, String puntoSalida,
                      String horario, int capacidad, BigDecimal costo) {
        this.idTransporte = idTransporte;
        this.idConcierto = idConcierto;
        this.tipo = tipo;
        this.puntoSalida = puntoSalida;
        this.horario = horario;
        this.capacidad = capacidad;
        this.costo = costo;
    }

    public UUID getIdTransporte() {
        return idTransporte;
    }

    public UUID getIdConcierto() {
        return idConcierto;
    }

    public String getTipo() {
        return tipo;
    }

    public String getPuntoSalida() {
        return puntoSalida;
    }

    public String getHorario() {
        return horario;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public BigDecimal getCosto() {
        return costo;
    }
}


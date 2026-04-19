package logiclayer.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

/**
 * Representa un concierto en el sistema.
 * Contiene artista, fecha, hora, lugar y capacidad total.
 */
public class Concierto {

    private final UUID idConcierto;
    private final String artista;
    private final LocalDate fecha;
    private final LocalTime hora;
    private final String lugar;
    private final int capacidadTotal;

    public Concierto(UUID idConcierto, String artista, LocalDate fecha, LocalTime hora,
                     String lugar, int capacidadTotal) {
        this.idConcierto = idConcierto;
        this.artista = artista;
        this.fecha = fecha;
        this.hora = hora;
        this.lugar = lugar;
        this.capacidadTotal = capacidadTotal;
    }

    public UUID getIdConcierto() {
        return idConcierto;
    }

    public String getArtista() {
        return artista;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public String getLugar() {
        return lugar;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }
}


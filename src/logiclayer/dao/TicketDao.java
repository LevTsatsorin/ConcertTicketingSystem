package logiclayer.dao;

import logiclayer.model.Ticket;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz DAO para la gestión de tickets.
 */
public interface TicketDao {

    void save(Ticket ticket);

    Ticket findById(UUID id);

    Ticket findByCodigo(String codigo);

    List<Ticket> findAll();

    List<Ticket> findByConcierto(UUID idConcierto);

    List<Ticket> findBySector(UUID idSector);

    void delete(UUID id);
}


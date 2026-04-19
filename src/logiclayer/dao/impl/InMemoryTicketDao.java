package logiclayer.dao.impl;

import logiclayer.dao.TicketDao;
import logiclayer.model.Ticket;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación en memoria del DAO de tickets.
 */
public class InMemoryTicketDao implements TicketDao {

    private final Map<UUID, Ticket> store = new LinkedHashMap<>();

    @Override
    public void save(Ticket ticket) {
        store.put(ticket.getIdTicket(), ticket);
    }

    @Override
    public Ticket findById(UUID id) {
        return store.get(id);
    }

    @Override
    public Ticket findByCodigo(String codigo) {
        for (Ticket t : store.values()) {
            if (t.getCodigo().equals(codigo)) {
                return t;
            }
        }
        return null;
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Ticket> findByConcierto(UUID idConcierto) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket t : store.values()) {
            if (t.getIdConcierto().equals(idConcierto)) {
                result.add(t);
            }
        }
        return result;
    }

    @Override
    public List<Ticket> findBySector(UUID idSector) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket t : store.values()) {
            if (t.getIdSector().equals(idSector)) {
                result.add(t);
            }
        }
        return result;
    }

    @Override
    public void delete(UUID id) {
        store.remove(id);
    }
}


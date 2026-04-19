package logiclayer.dao.impl;

import logiclayer.dao.ConciertoDao;
import logiclayer.model.Concierto;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación en memoria del DAO de conciertos.
 */
public class InMemoryConciertoDao implements ConciertoDao {

    private final Map<UUID, Concierto> store = new LinkedHashMap<>();

    @Override
    public void save(Concierto concierto) {
        store.put(concierto.getIdConcierto(), concierto);
    }

    @Override
    public Concierto findById(UUID id) {
        return store.get(id);
    }

    @Override
    public List<Concierto> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(UUID id) {
        store.remove(id);
    }
}


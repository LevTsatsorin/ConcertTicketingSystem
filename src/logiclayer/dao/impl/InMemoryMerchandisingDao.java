package logiclayer.dao.impl;

import logiclayer.dao.MerchandisingDao;
import logiclayer.model.Merchandising;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación en memoria del DAO de merchandising.
 */
public class InMemoryMerchandisingDao implements MerchandisingDao {

    private final Map<UUID, Merchandising> store = new LinkedHashMap<>();

    @Override
    public void save(Merchandising merchandising) {
        store.put(merchandising.getIdMerchandising(), merchandising);
    }

    @Override
    public Merchandising findById(UUID id) {
        return store.get(id);
    }

    @Override
    public List<Merchandising> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Merchandising> findByConcierto(UUID idConcierto) {
        List<Merchandising> result = new ArrayList<>();
        for (Merchandising m : store.values()) {
            if (m.getIdConcierto().equals(idConcierto)) {
                result.add(m);
            }
        }
        return result;
    }

    @Override
    public void delete(UUID id) {
        store.remove(id);
    }
}


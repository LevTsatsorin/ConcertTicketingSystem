package logiclayer.dao.impl;

import logiclayer.dao.TransporteDao;
import logiclayer.model.Transporte;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación en memoria del DAO de transportes.
 */
public class InMemoryTransporteDao implements TransporteDao {

    private final Map<UUID, Transporte> store = new LinkedHashMap<>();

    @Override
    public void save(Transporte transporte) {
        store.put(transporte.getIdTransporte(), transporte);
    }

    @Override
    public Transporte findById(UUID id) {
        return store.get(id);
    }

    @Override
    public List<Transporte> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Transporte> findByConcierto(UUID idConcierto) {
        List<Transporte> result = new ArrayList<>();
        for (Transporte t : store.values()) {
            if (t.getIdConcierto().equals(idConcierto)) {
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


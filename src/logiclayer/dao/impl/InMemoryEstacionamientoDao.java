package logiclayer.dao.impl;

import logiclayer.dao.EstacionamientoDao;
import logiclayer.model.Estacionamiento;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación en memoria del DAO de estacionamientos.
 */
public class InMemoryEstacionamientoDao implements EstacionamientoDao {

    private final Map<UUID, Estacionamiento> store = new LinkedHashMap<>();

    @Override
    public void save(Estacionamiento estacionamiento) {
        store.put(estacionamiento.getIdEstacionamiento(), estacionamiento);
    }

    @Override
    public Estacionamiento findById(UUID id) {
        return store.get(id);
    }

    @Override
    public List<Estacionamiento> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Estacionamiento> findByConcierto(UUID idConcierto) {
        List<Estacionamiento> result = new ArrayList<>();
        for (Estacionamiento e : store.values()) {
            if (e.getIdConcierto().equals(idConcierto)) {
                result.add(e);
            }
        }
        return result;
    }

    @Override
    public void delete(UUID id) {
        store.remove(id);
    }
}


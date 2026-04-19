package logiclayer.dao.impl;

import logiclayer.dao.SectorDao;
import logiclayer.model.Sector;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación en memoria del DAO de sectores.
 */
public class InMemorySectorDao implements SectorDao {

    private final Map<UUID, Sector> store = new LinkedHashMap<>();

    @Override
    public void save(Sector sector) {
        store.put(sector.getIdSector(), sector);
    }

    @Override
    public Sector findById(UUID id) {
        return store.get(id);
    }

    @Override
    public List<Sector> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Sector> findByConcierto(UUID idConcierto) {
        List<Sector> result = new ArrayList<>();
        for (Sector s : store.values()) {
            if (s.getIdConcierto().equals(idConcierto)) {
                result.add(s);
            }
        }
        return result;
    }

    @Override
    public void delete(UUID id) {
        store.remove(id);
    }
}


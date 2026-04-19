package logiclayer.dao.impl;

import logiclayer.dao.CompraDao;
import logiclayer.model.Compra;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación en memoria del DAO de compras.
 */
public class InMemoryCompraDao implements CompraDao {

    private final Map<UUID, Compra> store = new LinkedHashMap<>();

    @Override
    public void save(Compra compra) {
        store.put(compra.getIdCompra(), compra);
    }

    @Override
    public Compra findById(UUID id) {
        return store.get(id);
    }

    @Override
    public List<Compra> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Compra> findByComprador(UUID idComprador) {
        List<Compra> result = new ArrayList<>();
        for (Compra c : store.values()) {
            if (c.getIdComprador().equals(idComprador)) {
                result.add(c);
            }
        }
        return result;
    }

    @Override
    public void delete(UUID id) {
        store.remove(id);
    }
}


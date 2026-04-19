package logiclayer.dao.impl;

import logiclayer.dao.UsuarioDao;
import logiclayer.model.Usuario;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación en memoria del DAO de usuarios.
 */
public class InMemoryUsuarioDao implements UsuarioDao {

    private final Map<UUID, Usuario> store = new LinkedHashMap<>();

    @Override
    public void save(Usuario usuario) {
        store.put(usuario.getIdUsuario(), usuario);
    }

    @Override
    public Usuario findById(UUID id) {
        return store.get(id);
    }

    @Override
    public List<Usuario> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(UUID id) {
        store.remove(id);
    }
}


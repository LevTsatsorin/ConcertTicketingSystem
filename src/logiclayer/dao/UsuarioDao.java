package logiclayer.dao;

import logiclayer.model.Usuario;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz DAO para la gestión de usuarios del sistema.
 */
public interface UsuarioDao {

    void save(Usuario usuario);

    Usuario findById(UUID id);

    List<Usuario> findAll();

    void delete(UUID id);
}


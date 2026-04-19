package logiclayer.dao;

import logiclayer.model.Compra;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz DAO para la gestión de compras.
 */
public interface CompraDao {

    void save(Compra compra);

    Compra findById(UUID id);

    List<Compra> findAll();

    List<Compra> findByComprador(UUID idComprador);

    void delete(UUID id);
}


package logiclayer.dao;

import logiclayer.model.Transporte;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz DAO para la gestión de transportes.
 */
public interface TransporteDao {

    void save(Transporte transporte);

    Transporte findById(UUID id);

    List<Transporte> findAll();

    List<Transporte> findByConcierto(UUID idConcierto);

    void delete(UUID id);
}


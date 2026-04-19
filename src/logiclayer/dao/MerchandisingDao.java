package logiclayer.dao;

import logiclayer.model.Merchandising;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz DAO para la gestión de merchandising.
 */
public interface MerchandisingDao {

    void save(Merchandising merchandising);

    Merchandising findById(UUID id);

    List<Merchandising> findAll();

    List<Merchandising> findByConcierto(UUID idConcierto);

    void delete(UUID id);
}


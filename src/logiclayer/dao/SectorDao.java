package logiclayer.dao;

import logiclayer.model.Sector;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz DAO para la gestión de sectores.
 */
public interface SectorDao {

    void save(Sector sector);

    Sector findById(UUID id);

    List<Sector> findAll();

    List<Sector> findByConcierto(UUID idConcierto);

    void delete(UUID id);
}


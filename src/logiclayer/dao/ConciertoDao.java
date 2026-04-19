package logiclayer.dao;

import logiclayer.model.Concierto;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz DAO para la gestión de conciertos.
 */
public interface ConciertoDao {

    void save(Concierto concierto);

    Concierto findById(UUID id);

    List<Concierto> findAll();

    void delete(UUID id);
}


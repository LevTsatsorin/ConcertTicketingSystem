package logiclayer.dao;

import logiclayer.model.Estacionamiento;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz DAO para la gestión de estacionamientos.
 */
public interface EstacionamientoDao {

    void save(Estacionamiento estacionamiento);

    Estacionamiento findById(UUID id);

    List<Estacionamiento> findAll();

    List<Estacionamiento> findByConcierto(UUID idConcierto);

    void delete(UUID id);
}


package es.iesquevedo.dao;

import es.iesquevedo.modelo.Socio;

import java.util.List;
import java.util.Optional;

public interface SocioDao {
    void load();

    void persist();

    Socio save(Socio socio);

    Socio remove(Socio socio);

    Optional<Socio> findByDni(String dni);

    List<Socio> findAll();

    boolean deleteByDni(String dni);
}

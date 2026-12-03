package dao;

import Entity.Dvd;

import java.util.List;
import java.util.Optional;

public interface DvdDao {
    Dvd save(Dvd d);
    Optional<Dvd> findById(String code);
    List<Dvd> findAll();
    boolean delete(String code);
}

package interfaces;

import Entity.Document;


import java.util.List;
import java.util.Optional;

public interface DocumentDao<T>{
    T save(T t );
    Optional<T> findById(String code);
    List<T> findAll();
    boolean delete(String code);
}
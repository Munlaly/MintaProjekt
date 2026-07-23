package edu.uhub.suma.backend.repository;

import java.util.List;

public interface BaseRepository<T, I> {
     T save(T entity);
     T update(T entity);
     void delete(T entity);
     T findById(I id);
     List<T> findAll();

}

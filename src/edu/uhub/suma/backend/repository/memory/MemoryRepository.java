package edu.uhub.suma.backend.repository.memory;

import edu.uhub.suma.backend.model.BaseEntity;
import edu.uhub.suma.backend.repository.BaseRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class MemoryRepository<T extends BaseEntity> implements BaseRepository<T, Long> {
    protected ConcurrentHashMap<Long, T> map = new ConcurrentHashMap<>();

    private AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public T save(T entity) {
        entity.setId(idGenerator.incrementAndGet());
        map.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public T update(T entity) {
        map.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void delete(T entity) {
        map.remove(entity.getId());
    }

    @Override
    public T findById(Long id) {
        return map.get(id);

    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(map.values());
    }
}

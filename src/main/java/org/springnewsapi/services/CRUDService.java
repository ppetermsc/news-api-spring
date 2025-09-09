package org.springnewsapi.services;

import org.springnewsapi.dto.NewsDTO;

import java.util.Collection;

public interface CRUDService<T> {
    T getById(Long id);
    Collection<T> getAll();
    void create(T news);
    void update(Long id, T news);
    void delete(Long id);
}

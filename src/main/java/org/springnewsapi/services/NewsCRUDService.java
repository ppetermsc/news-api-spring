package org.springnewsapi.services;

import org.springframework.stereotype.Service;
import org.springnewsapi.dto.NewsDTO;

import java.time.Instant;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class NewsCRUDService implements CRUDService<NewsDTO>{
    private final Map<Long, NewsDTO> newsStorage = new ConcurrentHashMap<>();
    long currentId = 1;

    @Override
    public NewsDTO getById(Long id) {
        System.out.println("Получаем новость с id " + id);
        return newsStorage.get(id);
    }

    @Override
    public Collection<NewsDTO> getAll() {
        System.out.println("Получаем список всех новостей: ");
        return newsStorage.values();
    }

    @Override
    public void create(NewsDTO news) {
        System.out.println("Создаем новость: ");
        news.setId(currentId++);
        news.setDate(Instant.now());
        newsStorage.put(news.getId(), news);
    }

    @Override
    public void update(Long id, NewsDTO news) {
        System.out.println("Изменяем новость с id " + id);
//        newsStorage.put(news.getId(), news);
        if (newsStorage.containsKey(id)) {
            news.setId(id); // Обновляем id чтобы сохранить его
            newsStorage.put(id, news);
        } else {
            throw new IllegalArgumentException("Новость с id " + id + " не существует.");
        }
    }

    @Override
    public void delete(Long id) {
        System.out.println("Удаляем новость с id " + id);
        newsStorage.remove(id);
    }
}

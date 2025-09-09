package org.springnewsapi.controllers;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springnewsapi.dto.NewsDTO;
import org.springnewsapi.services.NewsCRUDService;

@RestController
@RequestMapping("api/news")
public class NewsController {
    private final NewsCRUDService newsService;
    public NewsController(NewsCRUDService newsService) {
        this.newsService = newsService;
    }

    @GetMapping("/{id}")
    public NewsDTO getNewsById(@PathVariable Long id){
        return newsService.getById(id);
    }

    @GetMapping
    public Collection<NewsDTO> getAllNews(){
        NewsCRUDService localNewsService = newsService;
        return localNewsService.getAll();
    }

    @PostMapping
    public ResponseEntity createNews(@RequestBody NewsDTO newsDTO){
        newsService.create(newsDTO);
        return new ResponseEntity(HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity updateNews(@PathVariable Long id, @RequestBody NewsDTO newsDTO){
        newsService.update(id, newsDTO);
        return new ResponseEntity(HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity deleteComment(@PathVariable Long id){
        newsService.delete(id);
        return new ResponseEntity(HttpStatus.OK);
    }
}

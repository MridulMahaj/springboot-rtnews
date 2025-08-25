
package com.example.rtnews.controller;

import com.example.rtnews.model.News;
import com.example.rtnews.service.NewsService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/news")
public class NewsController {

    private final NewsService service;

    public NewsController(NewsService service) {
        this.service = service;
    }

    // Raw JSON passthrough
    @GetMapping(value = "/full-story/raw", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<String>> fullStoryRaw(
            @RequestParam @NotBlank String story,
            @RequestParam(defaultValue = "RELEVANCE") String sort,
            @RequestParam(defaultValue = "US") String country,
            @RequestParam(name = "lang", defaultValue = "en") String lang
    ) {
        return service.fullStoryRaw(story, sort, country, lang)
                .map(ResponseEntity::ok);
    }

    // Mapped to DTO list
    @GetMapping(value = "/full-story", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<List<News>> fullStory(
            @RequestParam @NotBlank String story,
            @RequestParam(defaultValue = "RELEVANCE") String sort,
            @RequestParam(defaultValue = "US") String country,
            @RequestParam(name = "lang", defaultValue = "en") String lang
    ) {
        return service.fullStoryTopNews(story, sort, country, lang);
    }
}

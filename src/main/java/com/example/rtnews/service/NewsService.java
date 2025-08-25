
package com.example.rtnews.service;

import com.example.rtnews.model.News;
import com.example.rtnews.model.NewsResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class NewsService {

    private final WebClient client;

    public NewsService(WebClient rapidApiWebClient) {
        this.client = rapidApiWebClient;
    }

    public Mono<String> fullStoryRaw(String story, String sort, String country, String lang) {
        return client.get()
                .uri(uri -> uri.path("/full-story-coverage")
                        .queryParam("story", story)
                        .queryParam("sort", sort)
                        .queryParam("country", country)
                        .queryParam("lang", lang)
                        .build())
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(String.class);
    }

    public Mono<List<News>> fullStoryTopNews(String story, String sort, String country, String lang) {
        return client.get()
                .uri(uri -> uri.path("/full-story-coverage")
                        .queryParam("story", story)
                        .queryParam("sort", sort)
                        .queryParam("country", country)
                        .queryParam("lang", lang)
                        .build())
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(NewsResponse.class)
                .map(resp -> resp.getData() != null ? resp.getData().getTop_news() : java.util.List.of());
    }
}

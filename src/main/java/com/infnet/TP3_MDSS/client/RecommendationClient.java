package com.infnet.TP3_MDSS.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class RecommendationClient {

    private final WebClient recommendationWebClient;

    public RecommendationClient(WebClient recommendationWebClient) {
        this.recommendationWebClient = recommendationWebClient;
    }

    public Mono<String> getRecommendationForBook(Long bookId) {
        return recommendationWebClient
                .get()
                .uri("/recommendation/{id}", bookId)
                .retrieve()
                .bodyToMono(String.class)
                .onErrorReturn("No recommendation available");
    }
}
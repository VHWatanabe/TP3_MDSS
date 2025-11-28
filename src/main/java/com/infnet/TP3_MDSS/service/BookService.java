package com.infnet.TP3_MDSS.service;

import com.infnet.TP3_MDSS.client.RecommendationClient;
import com.infnet.TP3_MDSS.domain.Book;
import com.infnet.TP3_MDSS.repository.BookRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final RecommendationClient recommendationClient;

    public BookService(BookRepository bookRepository,
                       RecommendationClient recommendationClient) {
        this.bookRepository = bookRepository;
        this.recommendationClient = recommendationClient;
    }

    public Flux<Book> findAll() {
        return Flux.defer(() -> Flux.fromIterable(bookRepository.findAll()))
                .subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Book> findById(Long id) {
        return Mono.fromCallable(() -> bookRepository.findById(id).orElse(null))
                .subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Book> save(Book book) {
        return Mono.fromCallable(() -> bookRepository.save(book))
                .subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> deleteById(Long id) {
        return Mono.fromRunnable(() -> bookRepository.deleteById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }

    public Mono<String> getBookRecommendation(Long id) {
        return findById(id)
                .flatMap(book -> recommendationClient.getRecommendationForBook(book.getId()));
    }
}
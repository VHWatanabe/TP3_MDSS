package com.infnet.TP3_MDSS.controller;

import com.infnet.TP3_MDSS.domain.Book;
import com.infnet.TP3_MDSS.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Book> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Book> getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Book> create(@RequestBody Book book) {
        return service.save(book);
    }

    @PutMapping("/{id}")
    public Mono<Book> update(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        return service.save(book);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.deleteById(id);
    }

    @GetMapping("/{id}/recommendation")
    public Mono<String> getRecommendation(@PathVariable Long id) {
        return service.getBookRecommendation(id);
    }
}
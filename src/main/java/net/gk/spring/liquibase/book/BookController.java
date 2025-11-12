package net.gk.spring.liquibase.book;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookRepository repo;

    @GetMapping
    public List<Book> all() {
        return repo.findAll();
    }


    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        Book saved = repo.save(book);
        return ResponseEntity.created(URI.create("/api/books/" + saved.getId())).body(saved);
    }
}

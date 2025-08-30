package com.example.springSecurity;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>(
            List.of(
                    new Book(1L, "1984", "George Orwell", "9780451524935", true),
                    new Book(2L, "Brave New World", "Aldous Huxley", "9780060850524", true)
            )
    );

    @GetMapping("/public")
    public List<Book> publicBooks() {
        return books.stream()
                .map(book -> new Book(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn(), book.isAvailable()))
                .collect(Collectors.toList());
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst().orElseThrow();
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @PostMapping
    public ResponseEntity<String> addBook(@RequestBody Book book) {
        books.add(book);
        return ResponseEntity.ok("Book added");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        books.removeIf(b -> b.getId().equals(id));
        return ResponseEntity.ok("Book deleted");
    }

}

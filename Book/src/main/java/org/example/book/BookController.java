package org.example.book;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    private final BookRepository bookRepository;
    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @PostMapping("/Book")
    public Book create(@RequestBody Book book) {
        return bookRepository.save(book);
    }
    @GetMapping("/Book")
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @GetMapping("/Book/{id}")
    public Book  findById(@PathVariable Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @PutMapping("/Book/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book request) {
        Book book = bookRepository.findById(id).orElseThrow();
        book.update(request);
        return bookRepository.save(book);
    }

    @DeleteMapping("Book/{id}")
    public void delete(@PathVariable Long id) {
        bookRepository.deleteById(id);
    }
}

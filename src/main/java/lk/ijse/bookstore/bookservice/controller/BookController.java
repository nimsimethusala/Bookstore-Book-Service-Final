package lk.ijse.bookstore.bookservice.controller;

import lk.ijse.bookstore.bookservice.dto.ResponseDTO;
import lk.ijse.bookstore.bookservice.entity.Book;
import lk.ijse.bookstore.bookservice.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping
    public ResponseEntity<ResponseDTO> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(new ResponseDTO("Success", books));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(book -> ResponseEntity.ok(new ResponseDTO("Success", book)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<ResponseDTO> searchBooks(@RequestParam String keyword) {
        List<Book> books = bookService.searchBooks(keyword);
        return ResponseEntity.ok(new ResponseDTO("Success", books));
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> createBook(@RequestBody Book book) {
        Book savedBook = bookService.saveBook(book);
        return ResponseEntity.ok(new ResponseDTO("Book created successfully", savedBook));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO> updateBook(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        Book updatedBook = bookService.saveBook(book);
        return ResponseEntity.ok(new ResponseDTO("Book updated successfully", updatedBook));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(new ResponseDTO("Book deleted successfully", null));
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<ResponseDTO> updateStock(@PathVariable Long id, @RequestParam int quantity) {
        bookService.updateStock(id, quantity);
        return ResponseEntity.ok(new ResponseDTO("Stock updated successfully", null));
    }
}

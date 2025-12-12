package com.example.bookstore.service.book;

import com.example.bookstore.dto.request.BookRequest;
import com.example.bookstore.dto.response.BookResponse;
import com.example.bookstore.exception.RuleException;
import com.example.bookstore.model.Book;
import com.example.bookstore.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public BookResponse save(BookRequest bookRequest) {
        Optional<Book> byName = bookRepository.findByName(bookRequest.getName());
        if (byName.isPresent()) {
            throw new RuleException("book.already.exists");
        }
        Book save = bookRepository.save(creatBook(bookRequest));
        return creatBookResponse(save);
    }

    private Book creatBook(BookRequest bookRequest) {
        return Book.builder()
                .name(bookRequest.getName())
                .price(bookRequest.getPrice())
                .build();

    }

    private BookResponse creatBookResponse(Book book) {
        return BookResponse.builder()
                .id(book.getId())
                .name(book.getName())
                .price(book.getPrice())
                .build();
    }

    @Override
    public Page<BookResponse> findAll(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(book -> BookResponse.builder()
                        .id(book.getId())
                        .name(book.getName())
                        .price(book.getPrice())
                        .build());
    }

    @Override
    public List<BookResponse> findByName(String name) {
        return bookRepository.findByNameContains(name)
                .stream().map(book -> BookResponse.builder()
                        .id(book.getId())
                        .name(book.getName())
                        .price(book.getPrice())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public BookResponse findById(Long id) {

        return creatBookResponse(findByIdReturnBook(id));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Book bookById = findByIdReturnBook(id);
        bookRepository.delete(bookById);
//        bookById.setDeleted(LocalDateTime.now());
    }
    private Book findByIdReturnBook(Long id){
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuleException("book.not.found"));
    }


}

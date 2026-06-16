package com.example.demominiprojecthackathongontap.service;

import com.example.demominiprojecthackathongontap.exception.BookNotFoundException;
import com.example.demominiprojecthackathongontap.model.Book;
import com.example.demominiprojecthackathongontap.repository.BookRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Service
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book getBookById(Long id){
        return bookRepository.findById(id).orElseThrow(()-> {
            log.warn("Không tìm thấy sách với id"+id);
            return new BookNotFoundException("Không tìm thấy sách với id"+id);
        });
    }

    public Book addBook(Book newBook){
        return bookRepository.save(newBook);
    }

    public Book updateBook(Long id,Book bookDetail){
        Book existBook = bookRepository.findById(id).orElseThrow(()-> {
            log.warn("Không tìm thấy sách với id " + id);
            return new BookNotFoundException("Không tìm thấy sách với id " + id);
        });
        existBook.setAuthor(bookDetail.getAuthor());
        existBook.setTitle(bookDetail.getTitle());
        existBook.setPublishedYear(bookDetail.getPublishedYear());
        existBook.setQuantity(bookDetail.getQuantity());
        return bookRepository.save(existBook);
    }

    public void deleteBook(Long id){
        Book existBook = bookRepository.findById(id).orElseThrow(()-> {
            log.warn("Không tìm thấy sách với id " + id);
            return new BookNotFoundException("Không tìm thấy sách với id " + id);
        });
        bookRepository.delete(existBook);
    }

}

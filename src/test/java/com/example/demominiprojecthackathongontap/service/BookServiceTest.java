package com.example.demominiprojecthackathongontap.service;

import com.example.demominiprojecthackathongontap.exception.BookNotFoundException;
import com.example.demominiprojecthackathongontap.model.Book;
import com.example.demominiprojecthackathongontap.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book sampleBook;

    @BeforeEach
    void setUp() {
        // Khởi tạo dữ liệu mẫu trước mỗi test case
        sampleBook = new Book();
        sampleBook.setId(1L);
        sampleBook.setTitle("Clean Code");
        sampleBook.setAuthor("Robert C. Martin");
        sampleBook.setPublishedYear(2008);
        sampleBook.setQuantity(15);
    }

    // Test case 1: Trả về danh sách không rỗng khi có dữ liệu
    @Test
    void getAllBooks_ReturnList() {
        when(bookRepository.findAll()).thenReturn(Arrays.asList(sampleBook));

        List<Book> result = bookService.getAllBooks();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());
    }

    // Test case 2: Trả về đúng Book khi ID tồn tại
    @Test
    void getById_Found() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(sampleBook));

        Book result = bookService.getBookById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    // Test case 3: Ném RuntimeException (BookNotFoundException) khi ID không tồn tại
    @Test
    void getById_NotFound_ThrowException() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> {
            bookService.getBookById(99L);
        });
    }

    // Test case 4: Thêm thành công và trả về book vừa tạo
    @Test
    void addBook_Success() {
        when(bookRepository.save(any(Book.class))).thenReturn(sampleBook);

        Book result = bookService.addBook(sampleBook);

        assertNotNull(result);
        assertEquals("Robert C. Martin", result.getAuthor());
    }

    // Test case 5: Gọi remove đúng phần tử khi ID hợp lệ
    @Test
    void deleteBook_RemovesCorrectElement() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(sampleBook));
        doNothing().when(bookRepository).delete(sampleBook);

        bookService.deleteBook(1L);

        // Kiểm tra xem hàm delete của repository có được gọi đúng 1 lần với object tương ứng không
        verify(bookRepository, times(1)).delete(sampleBook);
    }
}
package com.example.prototype;

import com.example.prototype.dto.BookDTO;
import com.example.prototype.models.Book;
import com.example.prototype.repository.BookRepository;
import com.example.prototype.service.BookService;
import org.antlr.v4.runtime.misc.LogManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class ServiceTest {
    @Autowired
    private BookService bookService;

    @Test
    void getAllTest() {

        List<BookDTO> bookDtos = bookService.getAll();
        Assertions.assertNotNull(bookDtos);
        Assertions.assertNotEquals(0, bookDtos.size());

        for (int i = 0; i < bookDtos.size(); i++) {
            BookDTO dto = bookDtos.get(i);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getTitle());
            Assertions.assertNotNull(dto.getPrice());
        }

    }

    @Test
    void getByIdTest() {
        Random random = new Random();
        int randomIndex = random.nextInt(bookService.getAll().size());
        Long someIndex = bookService.getAll().get(randomIndex).getId();
        BookDTO itemDto = bookService.getById(someIndex);

        Assertions.assertNotNull(itemDto);
        Assertions.assertNotNull(itemDto.getId());
        Assertions.assertNotNull(itemDto.getTitle());
        Assertions.assertNotNull(itemDto.getPrice());

        BookDTO check = bookService.getById(-1L);
        Assertions.assertNull(check);

    }

    @Test
    void addTest() {

        BookDTO bookDTO = new BookDTO();
        bookDTO.setTitle("Parazite");
        bookDTO.setPrice(15000);

        BookDTO add = bookService.add(bookDTO);

        Assertions.assertNotNull(add);
        Assertions.assertNotNull(add.getTitle());
        Assertions.assertNotNull(add.getId());
        Assertions.assertNotNull(add.getPrice());

        BookDTO added = bookService.getById(add.getId());

        Assertions.assertNotNull(added);
        Assertions.assertNotNull(added.getId());
        Assertions.assertNotNull(added.getTitle());
        Assertions.assertNotNull(added.getPrice());

        Assertions.assertEquals(add.getId(), added.getId());
        Assertions.assertEquals(add.getTitle(), added.getTitle());
        Assertions.assertEquals(add.getPrice(), added.getPrice());

    }

    @Test
    void updateTest() {
        BookRepository bookRepository;
        Book saved = bookRepository.save(new Book(null, "wow", 20000,null,null));

        BookDTO updateDTO = new BookDTO(saved.getId(),"update",21000,null, null);

        BookDTO updated = bookService.update(saved.getId(), updateDTO);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals(updateDTO.getTitle(), updated.getTitle());
        Assertions.assertEquals(updateDTO.getPrice(), updated.getPrice());
    }
    @Test
    void deleteTest() {

        Random random = new Random();

        int randomIndex = random.nextInt(bookService.getAll().size());

        Long someIndex = bookService.getAll().get(randomIndex).getId();
    }
}
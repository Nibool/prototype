package com.example.prototype;

import com.example.prototype.dto.AuthorDTO;
import com.example.prototype.dto.BookDTO;
import com.example.prototype.mapper.BookMapper;
import com.example.prototype.models.Author;
import com.example.prototype.models.Book;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class BookMapperTest {
    @Autowired
    private BookMapper bookMapper;

    @Test
    void EntityToDTOtest()
    {
        Book book = new Book(1L,"Harry Potter",20000,null,null);
        BookDTO bookDto = bookMapper.toDto(book);
        Assertions.assertNotNull(bookDto);

        Assertions.assertEquals(book,bookDto);

        Assertions.assertNotNull(bookDto.getId());
        Assertions.assertNotNull(bookDto.getTitle());
        Assertions.assertNotNull(bookDto.getPrice());
    }

    @Test
    void DTOtoEntityTest(){
        BookDTO bookDto = new BookDTO(1L, "Banan", 21000,null,null);

        Book book = bookMapper.toEntity(bookDto);

        Assertions.assertNotNull(book);

        Assertions.assertEquals(bookDto,book);

        Assertions.assertNotNull(book.getTitle());
        Assertions.assertNotNull(book.getId());
        Assertions.assertNotNull(book.getPrice());
    }

    @Test
    void EntityListToDtoListTest(){
        List<Book> bookList = new ArrayList<>();
        bookList.add(new Book(1L, "Magzhan", 32000,null,null));
        bookList.add(new Book(2L, "Ybyrai", 43000,null,null));
        bookList.add(new Book(3L, "Magzhan", 34000,null,null));

        List<BookDTO> dtoList = bookMapper.toDtoList(bookList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertEquals(bookList.size(),dtoList.size());

        for(int i = 0; i < bookList.size(); i++){
            BookDTO bookDTO = dtoList.get(i);
            Book book = bookList.get(i);

            Assertions.assertNotNull(bookDTO);

            Assertions.assertEquals(book,bookDTO);
            Assertions.assertEquals(book.getId(),bookDTO.getId());
            Assertions.assertEquals(book.getTitle(),bookDTO.getTitle());
            Assertions.assertEquals(book.getPrice(),bookDTO.getPrice());

            Assertions.assertNotNull(bookDTO.getId());
            Assertions.assertNotNull(bookDTO.getTitle());
            Assertions.assertNotNull(bookDTO.getPrice());

        }
    }
}

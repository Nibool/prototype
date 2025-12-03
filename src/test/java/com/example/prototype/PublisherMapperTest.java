package com.example.prototype;


import com.example.prototype.dto.PublisherDTO;
import com.example.prototype.mapper.PublisherMapper;
import com.example.prototype.models.Publisher;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class PublisherMapperTest {

    private PublisherMapper bookMapper;

    @Test
    void EntityToDTOtest()
    {
        Publisher book = new Publisher(1L,"Harry Potter","Awwwa",null);
        PublisherDTO bookDto = bookMapper.toDto(book);
        Assertions.assertNotNull(bookDto);

        Assertions.assertEquals(book,bookDto);

        Assertions.assertNotNull(bookDto.getId());
        Assertions.assertNotNull(bookDto.getName());
        Assertions.assertNotNull(bookDto.getCountry());
    }

    @Test
    void DTOtoEntityTest(){
        PublisherDTO bookDto = new PublisherDTO(1L, "Banan", "Almaty");

        Publisher book = bookMapper.toEntity(bookDto);

        Assertions.assertNotNull(book);

        Assertions.assertEquals(bookDto,book);

        Assertions.assertNotNull(book.getCountry());
        Assertions.assertNotNull(book.getId());
        Assertions.assertNotNull(book.getName());
    }

    @Test
    void EntityListToDtoListTest(){
        List<Publisher> bookList = new ArrayList<>();
        bookList.add(new Publisher(1L, "Magzhan", "Almaty",null));
        bookList.add(new Publisher(2L, "Ybyrai", "Almaty",null));
        bookList.add(new Publisher(3L, "Magzhan", "Almaty",null));

        List<PublisherDTO> dtoList = bookMapper.toDtoList(bookList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertEquals(bookList.size(),dtoList.size());

        for(int i = 0; i < bookList.size(); i++){
            PublisherDTO bookDTO = dtoList.get(i);
            Publisher book = bookList.get(i);

            Assertions.assertNotNull(bookDTO);

            Assertions.assertEquals(book,bookDTO);
            Assertions.assertEquals(book.getId(),bookDTO.getId());
            Assertions.assertEquals(book.getName(),bookDTO.getName());
            Assertions.assertEquals(book.getCountry(),bookDTO.getCountry());

            Assertions.assertNotNull(bookDTO.getId());
            Assertions.assertNotNull(bookDTO.getName());
            Assertions.assertNotNull(bookDTO.getCountry());

        }
    }
}


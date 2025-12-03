package com.example.prototype;

import com.example.prototype.dto.AuthorDTO;
import com.example.prototype.mapper.AuthorMapper;
import com.example.prototype.models.Author;
import com.example.prototype.service.AuthorService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class AuthorMapperTest {
    @Autowired
    private AuthorMapper authorMapper;

    @Test
    void EntityToDTOtest()
    {
        Author author = new Author(1L, "Ibragim", 23);
        AuthorDTO authorDTO = authorMapper.toDto(author);
        Assertions.assertNotNull(authorDTO);

        Assertions.assertEquals(author,authorDTO);

        Assertions.assertNotNull(authorDTO.getId());
        Assertions.assertNotNull(authorDTO.getName());
        Assertions.assertNotNull(authorDTO.getAge());
    }

    @Test
    void DTOtoEntityTest(){
        AuthorDTO authorDTO = new AuthorDTO(1L, "Banan", 23, new ArrayList<>());

        Author author = authorMapper.toEntity(authorDTO);

        Assertions.assertNotNull(author);

        Assertions.assertEquals(authorDTO,author);

        Assertions.assertNotNull(author.getName());
        Assertions.assertNotNull(author.getId());
        Assertions.assertNotNull(author.getAge());
    }

    @Test
    void EntityListToDtoListTest(){
        List<Author> authorList = new ArrayList<>();
        authorList.add(new Author(1L, "Magzhan", 32));
        authorList.add(new Author(2L, "Ybyrai", 43));
        authorList.add(new Author(3L, "Magzhan", 34));

        List<AuthorDTO> dtoList = authorMapper.toDtoList(authorList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertEquals(authorList.size(),dtoList.size());

        for(int i = 0; i < authorList.size(); i++){
            AuthorDTO authorDTO = dtoList.get(i);
            Author author = authorList.get(i);

            Assertions.assertNotNull(authorDTO);

            Assertions.assertEquals(author,authorDTO);
            Assertions.assertEquals(author.getId(),authorDTO.getId());
            Assertions.assertEquals(author.getName(),authorDTO.getName());
            Assertions.assertEquals(author.getAge(),authorDTO.getAge());

            Assertions.assertNotNull(authorDTO.getId());
            Assertions.assertNotNull(authorDTO.getName());
            Assertions.assertNotNull(authorDTO.getAge());

        }
    }
}

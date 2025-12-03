package com.example.prototype.mapper;

import com.example.prototype.dto.AuthorDTO;
import com.example.prototype.models.Author;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    AuthorDTO toDto(Author author);
    Author toEntity(AuthorDTO authorDTO);

    List<AuthorDTO> toDtoList(List<Author> authors);
}

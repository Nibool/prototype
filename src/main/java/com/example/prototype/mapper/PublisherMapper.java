package com.example.prototype.mapper;

import com.example.prototype.dto.PublisherDTO;
import com.example.prototype.models.Publisher;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PublisherMapper {
    PublisherDTO toDto(Publisher publisher);
    Publisher toEntity(PublisherDTO publisherDTO);

    List<PublisherDTO> toDtoList(List<Publisher> publishers);
}

package com.example.prototype.service;

import com.example.prototype.dto.PublisherDTO;
import com.example.prototype.mapper.PublisherMapper;
import com.example.prototype.models.Publisher;
import com.example.prototype.repository.PublisherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PublisherService {
    private final PublisherRepository publisherRepository;
    private final PublisherMapper publisherMapper;

    public PublisherDTO create(PublisherDTO publisherDTO){
        Publisher publisher = publisherMapper.toEntity(publisherDTO);
        Publisher saved = publisherRepository.save(publisher);
        return publisherMapper.toDto(saved);
    }

    public List<PublisherDTO> getAll(){
        return publisherMapper.toDtoList(publisherRepository.findAll());
    }

    public PublisherDTO getById(Long id){
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No publisher with this id" + id));

        return publisherMapper.toDto(publisher);
    }

    public PublisherDTO update(Long id, PublisherDTO publisherDTO){
        Publisher existing = publisherRepository.findById(id)
                .orElseThrow(()->new RuntimeException("No publisher with this id" + id));
        existing.setName(publisherDTO.getName());
        existing.setCountry(publisherDTO.getCountry());
        Publisher updated = publisherRepository.save(existing);

        return publisherMapper.toDto(updated);
    }

    public void delete(Long id){
        publisherRepository.deleteById(id);
    }
}

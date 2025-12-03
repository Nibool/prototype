package com.example.prototype.service;


import com.example.prototype.dto.AuthorDTO;
import com.example.prototype.mapper.AuthorMapper;
import com.example.prototype.models.Author;
import com.example.prototype.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public AuthorDTO create(AuthorDTO authorDTO){
        Author author = authorMapper.toEntity(authorDTO);
        Author saved = authorRepository.save(author);

        return authorMapper.toDto(saved);
    }

    public List<AuthorDTO> getAll(){
        return authorMapper.toDtoList(authorRepository.findAll());
    }

    public AuthorDTO getById(Long id){
        return authorMapper.toDto(authorRepository.findById(id)
                .orElseThrow(()->new RuntimeException("No Author with this id" + id)));
    }

    public AuthorDTO update(Long id, AuthorDTO authorDTO){
        Author existing = authorRepository.findById(id)
                .orElseThrow(()->new RuntimeException("No Author with this id" + id));
        existing.setName(authorDTO.getName());
        existing.setAge(authorDTO.getAge());
        Author updated = authorRepository.save(existing);

        return authorMapper.toDto(updated);
    }

    public void delete(Long id){
        authorRepository.deleteById(id);
    }
}

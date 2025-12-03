package com.example.prototype.service;

import com.example.prototype.dto.BookDTO;
import com.example.prototype.mapper.BookMapper;
import com.example.prototype.models.Book;
import com.example.prototype.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookDTO create(BookDTO bookDTO){
        Book book = bookMapper.toEntity(bookDTO);
        Book saved = bookRepository.save(book);
        return bookMapper.toDto(saved);
    }

    public List<BookDTO> getAll(){
        return bookMapper.toDtoList(bookRepository.findAll());
    }

    public BookDTO getById(Long id){
        return bookMapper.toDto(bookRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No book with this id" + id)));
    }

    public BookDTO add(BookDTO bookDTO){
        return bookMapper.toDto(bookRepository.save(bookMapper.toEntity(bookDTO)));
    }

    public BookDTO update(Long id, BookDTO bookDTO){
        Book existing = bookRepository.findById(id)
                .orElseThrow(()->new RuntimeException("No book with this id" + id));

        existing.setTitle(bookDTO.getTitle());
        existing.setPrice(bookDTO.getPrice());
        Book updated = bookRepository.save(existing);

        return bookMapper.toDto(updated);
    }

    public boolean delete(Long id)
    {
        bookRepository.deleteById(id);
        Book book = bookRepository.findById(id).orElse(null);

        if(Objects.isNull(book)){
            return true;
        }
        return false;
    }
}

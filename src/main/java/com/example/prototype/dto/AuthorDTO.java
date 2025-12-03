package com.example.prototype.dto;

import com.example.prototype.models.Book;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AuthorDTO {
    private Long id;
    private String name;
    private int age;

    @ManyToMany(mappedBy = "authors")
    private List<Book>books;
}

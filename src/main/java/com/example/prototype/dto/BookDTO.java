package com.example.prototype.dto;

import com.example.prototype.models.Author;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {
    private Long id;
    private String title;
    private double price;
    private PublisherDTO publisher;
    private List<Author> authors;

}

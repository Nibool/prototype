package com.example.prototype.controller;

import com.example.prototype.dto.PublisherDTO;
import com.example.prototype.service.PublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/publishers")
public class PublisherController {
    private final PublisherService publisherService;

    @PostMapping
    public PublisherDTO createPublishers(@RequestBody PublisherDTO publisherDTO){
        return publisherService.create(publisherDTO);
    }

    @GetMapping
    public List<PublisherDTO> getAllPublishers(){
        return publisherService.getAll();
    }

    @GetMapping("/{id}")
    public PublisherDTO getById(@PathVariable Long id){
        return publisherService.getById(id);
    }

    @PutMapping("/{id}")
    public PublisherDTO updateById(@PathVariable Long id, @RequestBody PublisherDTO publisherDTO){
        return publisherService.update(id, publisherDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        publisherService.delete(id);
    }
}

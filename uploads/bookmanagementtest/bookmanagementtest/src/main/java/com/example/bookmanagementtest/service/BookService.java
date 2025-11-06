package com.example.bookmanagementtest.service;

import com.example.bookmanagementtest.service.dto.BookDTO;

import java.util.List;
import java.util.Optional;

public interface BookService {

    List<BookDTO> findAll();

    Optional<BookDTO> findById(Long id);

    BookDTO save(BookDTO bookDTO);

    BookDTO update(BookDTO bookDTO);

    void delete(Long id);

    List<BookDTO> findByTitleContaining(String title);

    List<BookDTO> findByAuthors_Id(Long authorId);

    List<BookDTO> findByPublisherId(Long publisherId);
}
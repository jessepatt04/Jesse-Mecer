package com.example.bookmanagementtest.service;

import com.example.bookmanagementtest.service.dto.AuthorDTO;

import java.util.List;
import java.util.Optional;

public interface AuthorService {

    List<AuthorDTO> findAll();

    Optional<AuthorDTO> findById(Long id);

    AuthorDTO save(AuthorDTO authorDTO);

    AuthorDTO update(AuthorDTO authorDTO);

    void delete(Long id);
}
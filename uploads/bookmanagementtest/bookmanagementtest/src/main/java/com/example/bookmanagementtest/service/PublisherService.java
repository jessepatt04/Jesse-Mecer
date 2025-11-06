package com.example.bookmanagementtest.service;

import com.example.bookmanagementtest.service.dto.PublisherDTO;

import java.util.List;
import java.util.Optional;

public interface PublisherService {

    List<PublisherDTO> findAll();

    Optional<PublisherDTO> findById(Long id);

    PublisherDTO save(PublisherDTO publisherDTO);

    PublisherDTO update(PublisherDTO publisherDTO);

    void delete(Long id);
}
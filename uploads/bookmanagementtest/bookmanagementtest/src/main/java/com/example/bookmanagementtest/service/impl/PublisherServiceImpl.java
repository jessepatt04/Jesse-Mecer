package com.example.bookmanagementtest.service.impl;

import com.example.bookmanagementtest.domain.Publisher;
import com.example.bookmanagementtest.repository.PublisherRepository;
import com.example.bookmanagementtest.service.dto.PublisherDTO;
import com.example.bookmanagementtest.service.mapper.PublisherMapper;
import com.example.bookmanagementtest.service.PublisherService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;
    private final PublisherMapper publisherMapper;

    public PublisherServiceImpl(PublisherRepository publisherRepository, PublisherMapper publisherMapper) {
        this.publisherRepository = publisherRepository;
        this.publisherMapper = publisherMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PublisherDTO> findAll() {
        return publisherRepository.findAll().stream()
                .map(publisherMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PublisherDTO> findById(Long id) {
        return publisherRepository.findById(id)
                .map(publisherMapper::toDto);
    }

    @Override
    public PublisherDTO save(PublisherDTO publisherDTO) {
        Publisher publisher = publisherMapper.toEntity(publisherDTO);
        publisher = publisherRepository.save(publisher);
        return publisherMapper.toDto(publisher);
    }

    @Override
    public PublisherDTO update(PublisherDTO publisherDTO) {
        Publisher publisher = publisherMapper.toEntity(publisherDTO);
        publisher = publisherRepository.save(publisher);
        return publisherMapper.toDto(publisher);
    }

    @Override
    public void delete(Long id) {
        publisherRepository.deleteById(id);
    }
}
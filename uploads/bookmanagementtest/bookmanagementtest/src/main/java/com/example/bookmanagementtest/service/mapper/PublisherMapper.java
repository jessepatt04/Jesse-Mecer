package com.example.bookmanagementtest.service.mapper;

import com.example.bookmanagementtest.domain.Publisher;
import com.example.bookmanagementtest.service.dto.PublisherDTO;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PublisherMapper {
    PublisherDTO toDto(Publisher publisher);

    Publisher toEntity(PublisherDTO dto);
}
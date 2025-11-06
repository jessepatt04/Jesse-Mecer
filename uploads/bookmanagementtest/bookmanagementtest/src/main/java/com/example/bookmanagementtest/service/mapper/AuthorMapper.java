package com.example.bookmanagementtest.service.mapper;

import com.example.bookmanagementtest.domain.Author;
import com.example.bookmanagementtest.service.dto.AuthorDTO;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    AuthorDTO toDto(Author author);

    Author toEntity(AuthorDTO dto);
}

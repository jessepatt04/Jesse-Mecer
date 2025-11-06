package com.example.bookmanagementtest.service.mapper;

import com.example.bookmanagementtest.domain.Book;
import com.example.bookmanagementtest.service.dto.BookDTO;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDTO toDto(Book book);

    Book toEntity(BookDTO dto);
}

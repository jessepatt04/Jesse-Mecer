package com.example.bookmanagementtest.service.mapper;

import com.example.bookmanagementtest.domain.Publisher;
import com.example.bookmanagementtest.service.dto.PublisherDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-06T11:34:17+0200",
    comments = "version: 1.6.0, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class PublisherMapperImpl implements PublisherMapper {

    @Override
    public PublisherDTO toDto(Publisher publisher) {
        if ( publisher == null ) {
            return null;
        }

        PublisherDTO publisherDTO = new PublisherDTO();

        return publisherDTO;
    }

    @Override
    public Publisher toEntity(PublisherDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Publisher publisher = new Publisher();

        return publisher;
    }
}

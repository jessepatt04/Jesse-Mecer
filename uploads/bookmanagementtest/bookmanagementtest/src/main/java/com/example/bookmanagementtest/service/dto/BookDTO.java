package com.example.bookmanagementtest.service.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Set;

public class BookDTO implements Serializable {
    private Long id;
    private String title;
    private String isbn;
    private LocalDate publicationDate;
    private Long publisherId;
    private Set<Long> authorIds;

    // getters and setters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public Long getPublisherId() {
        return publisherId;
    }

    public Set<Long> getAuthorIds() {
        return authorIds;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public void setPublisherId(Long publisherId) {
        this.publisherId = publisherId;
    }

    public void setAuthorIds(Set<Long> authorIds) {
        this.authorIds = authorIds;
    }
}

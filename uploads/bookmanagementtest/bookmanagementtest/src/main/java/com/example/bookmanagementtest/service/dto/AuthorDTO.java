package com.example.bookmanagementtest.service.dto;

import java.io.Serializable;
import java.util.Set;

public class AuthorDTO implements Serializable {
    private Long id;
    private String name;
    private String bio;
    private Set<Long> bookIds; // reference to related books

    // getters and setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBio() {
        return bio;
    }

    public Set<Long> getBookIds() {
        return bookIds;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public void setBookIds(Set<Long> bookIds) {
        this.bookIds = bookIds;
    }


}


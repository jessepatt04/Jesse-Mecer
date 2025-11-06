package com.example.bookmanagementtest.service.dto;

import java.io.Serializable;

public class PublisherDTO implements Serializable {
    private Long id;
    private String name;
    private String address;

    // getters and setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

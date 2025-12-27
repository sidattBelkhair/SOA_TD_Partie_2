package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "DeleteServerRequest")
public class DeleteServerRequest {
    private Long id;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}

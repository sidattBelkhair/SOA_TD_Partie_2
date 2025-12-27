package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "DeleteServerResponse")
public class DeleteServerResponse {
    private String message;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}

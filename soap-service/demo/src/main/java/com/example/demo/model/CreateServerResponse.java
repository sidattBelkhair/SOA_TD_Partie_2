package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "CreateServerResponse")
public class CreateServerResponse {

    private Server server;

    public Server getServer() { return server; }
    public void setServer(Server server) { this.server = server; }
}

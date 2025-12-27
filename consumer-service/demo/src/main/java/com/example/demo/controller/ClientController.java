package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.model.Server;

@RestController
@RequestMapping("/client/servers")
public class ClientController {

    @Autowired
    private RestTemplate restTemplate;

    private final String middleUrl = "http://localhost:8081/api/servers";

    @PostMapping
    public Server createServer(@RequestBody Server server) {
        return restTemplate.postForObject(middleUrl, server, Server.class);
    }
}

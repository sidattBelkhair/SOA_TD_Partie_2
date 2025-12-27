package com.example.demo.controller;

import com.example.demo.soap.SoapClient;
import com.example.demo.model.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/servers")
public class ServerController {

    @Autowired
    private SoapClient soapClient;

    @PostMapping
    public Server createServer(@RequestBody Server server) {
        CreateServerRequest request = new CreateServerRequest();
        request.setName(server.getName());
        request.setIpAddress(server.getIpAddress());
        CreateServerResponse response = soapClient.createServer(request);
        return response.getServer();
    }
}

package com.example.demo.endpoint;

import com.example.demo.model.*;
import com.example.demo.repository.ServerRepository;
import org.springframework.ws.server.endpoint.annotation.*;

@Endpoint
public class ServerEndpoint {

    private static final String NAMESPACE = "http://example.com/soap";

    private final ServerRepository repository;

    // Injection par constructeur (RECOMMANDÉ)
    public ServerEndpoint(ServerRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PayloadRoot(namespace = NAMESPACE, localPart = "CreateServerRequest")
    @ResponsePayload
    public CreateServerResponse create(@RequestPayload CreateServerRequest request) {

        Server server = new Server();
        server.setName(request.getName());
        server.setIpAddress(request.getIpAddress());
        server.setStatus(true);

        Server saved = repository.save(server);

        CreateServerResponse response = new CreateServerResponse();
        response.setServer(saved);
        return response;
    }

    // DELETE
    @PayloadRoot(namespace = NAMESPACE, localPart = "DeleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse delete(@RequestPayload DeleteServerRequest request) {

        repository.deleteById(request.getId());

        DeleteServerResponse response = new DeleteServerResponse();
        response.setMessage("Server deleted successfully");
        return response;
    }
}

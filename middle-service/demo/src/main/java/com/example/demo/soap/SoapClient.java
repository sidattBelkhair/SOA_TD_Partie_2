package com.example.demo.soap;

import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.WebServiceTemplate;
import com.example.demo.model.CreateServerRequest;
import com.example.demo.model.CreateServerResponse;

@Component
public class SoapClient {
    private final WebServiceTemplate webServiceTemplate = new WebServiceTemplate();
    private final String soapUrl = "http://localhost:8080/ws";

    public CreateServerResponse createServer(CreateServerRequest request) {
        return (CreateServerResponse) webServiceTemplate.marshalSendAndReceive(soapUrl, request);
    }
}

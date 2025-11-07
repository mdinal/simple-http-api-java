package com.example.api.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.boot.test.web.client.TestRestTemplate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldControllerIT {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String baseUrl() {
        return "http://localhost:" + port;
    }

    @Test
    void validNameFirstHalfReturns200() {
        ResponseEntity<String> resp = restTemplate.getForEntity(baseUrl() + "/hello-world?name=alice", String.class);
        assertEquals(HttpStatus.OK, resp.getStatusCode());
        assertEquals("{\"message\":\"Hello Alice\"}", resp.getBody());
    }

    @Test
    void invalidNameSecondHalfReturns400() {
        ResponseEntity<String> resp = restTemplate.getForEntity(baseUrl() + "/hello-world?name=nancy", String.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
        assertEquals("{\"error\":\"Invalid Input\"}", resp.getBody());
    }

    @Test
    void missingNameReturns400() {
        ResponseEntity<String> resp = restTemplate.getForEntity(baseUrl() + "/hello-world", String.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
        assertEquals("{\"error\":\"Invalid Input\"}", resp.getBody());
    }

    @Test
    void emptyNameReturns400() {
        ResponseEntity<String> resp = restTemplate.getForEntity(baseUrl() + "/hello-world?name=", String.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
        assertEquals("{\"error\":\"Invalid Input\"}", resp.getBody());
    }

}

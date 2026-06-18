package com.example.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ApiControllerTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testLogin() {
        String loginRequest = "{\"username\":\"admin\", \"password\":\"1234\"}";
        ResponseEntity<String> response = restTemplate.postForEntity("/api/login", loginRequest, String.class);

        assertEquals(200, response.getStatusCodeValue());
        assert(response.getBody().contains("token"));
    }

    @Test
    public void testGetUser() {
        ResponseEntity<String> response = restTemplate.getForEntity("/api/users/42", String.class);

        assertEquals(200, response.getStatusCodeValue());
        assert(response.getBody().replace(" ", "").contains("\"id\":42"));
    }
}

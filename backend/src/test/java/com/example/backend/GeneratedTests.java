package com.example.backend;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.net.http.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class GeneratedTests {
    @LocalServerPort
    int port;
    Map<String, String> DEFAULT_HEADERS = new HashMap<>();
    HttpClient client;

    @BeforeEach
    void setup() {
        client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
        DEFAULT_HEADERS.put("Content-Type", "application/json");
        DEFAULT_HEADERS.put("X-App", "TestLangDemo");
    }

    @Test
    void test_Login() throws Exception {
        String BASE = "http://localhost:" + port;
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(BASE + "/api/login"))
            .timeout(Duration.ofSeconds(10))
            .POST(HttpRequest.BodyPublishers.ofString("{ \"username\": \"admin\", \"password\": \"1234\" }", StandardCharsets.UTF_8));

        for (var e : DEFAULT_HEADERS.entrySet()) b.header(e.getKey(), e.getValue());

        HttpResponse<String> resp = client.send(b.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

        assertEquals(200, resp.statusCode());
        assertTrue(resp.headers().firstValue("Content-Type").orElse("").toLowerCase().contains("json"));
        assertTrue(resp.body().replace(" ", "").contains("\"token\":"));
    }

    @Test
    void test_GetUser() throws Exception {
        String BASE = "http://localhost:" + port;
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(BASE + "/api/users/42"))
            .timeout(Duration.ofSeconds(10))
            .GET();

        for (var e : DEFAULT_HEADERS.entrySet()) b.header(e.getKey(), e.getValue());

        HttpResponse<String> resp = client.send(b.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

        assertEquals(200, resp.statusCode());
        assertTrue(resp.body().replace(" ", "").contains("\"id\":42"));
    }

}


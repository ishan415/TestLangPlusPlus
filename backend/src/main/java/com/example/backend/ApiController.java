package com.example.backend;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> loginJson(@RequestBody Map<String, String> credentials) {
        System.out.println("loginJson creds=" + credentials);
        Map<String, String> response = new HashMap<>();
        String username = credentials.get("username");
        String password = credentials.get("password");

        if ("admin".equals(username) && "1234".equals(password)) {
            response.put("token", "some-fake-token");
        } else {
            response.put("error", "Invalid credentials");
        }

        return response;
    }

    @PostMapping(value = "/login", consumes = MediaType.TEXT_PLAIN_VALUE)
    public Map<String, String> loginText(@RequestBody String body) {
        System.out.println("loginText body=" + body);
        Map<String, String> response = new HashMap<>();
        String username = extractJsonValue(body, "username");
        String password = extractJsonValue(body, "password");

        if ("admin".equals(username) && "1234".equals(password)) {
            response.put("token", "some-fake-token");
        } else {
            response.put("error", "Invalid credentials");
        }

        return response;
    }

    private String extractJsonValue(String json, String key) {
        if (json == null) return "";
        String pattern = "\"" + key + "\"\\s*:\\s*\"([^\"]+)\"";
        java.util.regex.Matcher m = java.util.regex.Pattern.compile(pattern).matcher(json);
        return m.find() ? m.group(1) : "";
    }

    @GetMapping("/users/{id}")
    public Map<String, Object> getUser(@PathVariable("id") int id) {
        Map<String, Object> user = new HashMap<>();
        if (id == 42) {
            user.put("id", 42);
            user.put("name", "John Doe");
            user.put("role", "Admin");
        } else {
            user.put("error", "User not found");
        }

        return user;
    }

    @PutMapping("/users/{id}")
    public Map<String, Object> updateUser(@PathVariable("id") int id, @RequestBody Map<String, String> body) {
        Map<String, Object> response = new HashMap<>();
        if (id == 42) {
            response.put("updated", true);
            response.put("role", body.get("role"));
        } else {
            response.put("error", "User not found");
        }

        return response;
    }
}

package com.example.http;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {

    private final HttpClient client = HttpClient.newHttpClient();
    private String baseUrl;
    private String resourceName;

    public ApiClient(String baseUrl, String resourceName) {
        this.baseUrl = baseUrl;
        this.resourceName = resourceName;
    }

    public void setResource(String baseUrl, String resourceName) {
        this.baseUrl = baseUrl;
        this.resourceName = resourceName;
    }

    public String getResourceName() {
        return resourceName;
    }

    public HttpResponse<String> getAll() throws Exception {
        return send(HttpRequest.newBuilder()
                .uri(URI.create(baseUrl))
                .GET()
                .build());
    }

    public HttpResponse<String> getById(int id) throws Exception {
        return send(HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + id))
                .GET()
                .build());
    }

    public HttpResponse<String> post(String body) throws Exception {
        return send(HttpRequest.newBuilder()
                .uri(URI.create(baseUrl))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build());
    }

    public HttpResponse<String> put(int id, String body) throws Exception {
        return send(HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(body))
                .build());
    }

    public HttpResponse<String> delete(int id) throws Exception {
        return send(HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + id))
                .DELETE()
                .build());
    }

    private HttpResponse<String> send(HttpRequest request) throws Exception {
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}

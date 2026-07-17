package com.example.command;

import com.example.handler.ResourceHandler;
import com.example.http.ApiClient;
import com.example.json.JsonUtils;

import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Scanner;

public class PostCommand implements Command {

    private final ApiClient apiClient;
    private final Map<String, ResourceHandler> handlers;

    public PostCommand(ApiClient apiClient, Map<String, ResourceHandler> handlers) {
        this.apiClient = apiClient;
        this.handlers = handlers;
    }

    @Override
    public String getName() {
        return "post";
    }

    @Override
    public void execute(String[] args, Scanner scanner) {
        ResourceHandler handler = handlers.get(apiClient.getResourceName());
        String body = handler.buildPostBody(scanner);
        try {
            HttpResponse<String> response = apiClient.post(body);
            System.out.println("Status: " + response.statusCode());
            System.out.println(JsonUtils.prettyPrint(response.body()));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

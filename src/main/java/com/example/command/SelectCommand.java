package com.example.command;

import com.example.http.ApiClient;

import java.util.Map;
import java.util.Scanner;

public class SelectCommand implements Command {

    private final ApiClient apiClient;
    private final Map<String, String> resources;

    public SelectCommand(ApiClient apiClient, Map<String, String> resources) {
        this.apiClient = apiClient;
        this.resources = resources;
    }

    @Override
    public String getName() {
        return "select";
    }

    @Override
    public void execute(String[] args, Scanner scanner) {
        if (args.length == 0) {
            System.out.println("Usage: select <resource>");
            System.out.println("Available: " + String.join(", ", resources.keySet()));
            return;
        }
        String resource = args[0].toLowerCase();
        String url = resources.get(resource);
        if (url == null) {
            System.out.println("Unknown resource: " + resource);
            System.out.println("Available: " + String.join(", ", resources.keySet()));
        } else {
            apiClient.setResource(url, resource);
            System.out.println("Switched to resource: " + resource);
        }
    }
}

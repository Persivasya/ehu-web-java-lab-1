package com.example.command;

import com.example.http.ApiClient;
import com.example.json.JsonUtils;

import java.net.http.HttpResponse;
import java.util.Scanner;

public class GetAllCommand implements Command {

    private final ApiClient apiClient;

    public GetAllCommand(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public String getName() {
        return "get-all";
    }

    @Override
    public void execute(String[] args, Scanner scanner) {
        try {
            HttpResponse<String> response = apiClient.getAll();
            System.out.println("Status: " + response.statusCode());
            System.out.println(JsonUtils.prettyPrint(response.body()));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

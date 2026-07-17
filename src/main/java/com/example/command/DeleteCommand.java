package com.example.command;

import com.example.http.ApiClient;
import com.example.json.JsonUtils;

import java.net.http.HttpResponse;
import java.util.Scanner;

public class DeleteCommand implements Command {

    private final ApiClient apiClient;

    public DeleteCommand(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public String getName() {
        return "delete";
    }

    @Override
    public void execute(String[] args, Scanner scanner) {
        if (args.length == 0) {
            System.out.println("Usage: delete <id>");
            return;
        }
        try {
            int id = Integer.parseInt(args[0]);
            HttpResponse<String> response = apiClient.delete(id);
            System.out.println("Status: " + response.statusCode());
            System.out.println(JsonUtils.prettyPrint(response.body()));
        } catch (NumberFormatException e) {
            System.out.println("Invalid id: " + args[0]);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

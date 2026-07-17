package com.example.command;

import com.example.handler.ResourceHandler;
import com.example.http.ApiClient;
import com.example.json.JsonUtils;

import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Scanner;

public class GetCommand implements Command {

    private final ApiClient apiClient;
    private final Map<String, ResourceHandler> handlers;

    public GetCommand(ApiClient apiClient, Map<String, ResourceHandler> handlers) {
        this.apiClient = apiClient;
        this.handlers = handlers;
    }

    @Override
    public String getName() {
        return "get";
    }

    @Override
    public void execute(String[] args, Scanner scanner) {
        if (args.length == 0) {
            System.out.println("Usage: get <id>");
            return;
        }
        try {
            int id = Integer.parseInt(args[0]);
            HttpResponse<String> response = apiClient.getById(id);
            System.out.println("Status: " + response.statusCode());
            ResourceHandler handler = handlers.get(apiClient.getResourceName());
            String output = handler.parseGetByIdResponse(response.body())
                    .orElseGet(() -> JsonUtils.prettyPrint(response.body()));
            System.out.println(output);
        } catch (NumberFormatException e) {
            System.out.println("Invalid id: " + args[0]);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

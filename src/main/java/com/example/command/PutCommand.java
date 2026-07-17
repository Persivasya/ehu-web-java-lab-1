package com.example.command;

import com.example.handler.ResourceHandler;
import com.example.http.ApiClient;
import com.example.json.JsonUtils;

import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Scanner;

public class PutCommand implements Command {

    private final ApiClient apiClient;
    private final Map<String, ResourceHandler> handlers;

    public PutCommand(ApiClient apiClient, Map<String, ResourceHandler> handlers) {
        this.apiClient = apiClient;
        this.handlers = handlers;
    }

    @Override
    public String getName() {
        return "put";
    }

    @Override
    public void execute(String[] args, Scanner scanner) {
        if (args.length == 0) {
            System.out.println("Usage: put <id>");
            return;
        }
        ResourceHandler handler = handlers.get(apiClient.getResourceName());
        if (!handler.supportsPut()) {
            System.out.println("PUT is not supported for resource: " + apiClient.getResourceName());
            return;
        }
        try {
            int id = Integer.parseInt(args[0]);
            String body = handler.buildPutBody(scanner);
            HttpResponse<String> response = apiClient.put(id, body);
            System.out.println("Status: " + response.statusCode());
            System.out.println(JsonUtils.prettyPrint(response.body()));
        } catch (NumberFormatException e) {
            System.out.println("Invalid id: " + args[0]);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

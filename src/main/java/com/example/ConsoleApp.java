package com.example;

import com.example.command.*;
import com.example.handler.*;
import com.example.http.ApiClient;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleApp {

    private static final Map<String, String> RESOURCES = Map.of(
            "todos", "https://jsonplaceholder.typicode.com/todos/",
            "posts", "https://jsonplaceholder.typicode.com/posts/",
            "users", "https://jsonplaceholder.typicode.com/users/");

    private static final Map<String, ResourceHandler> HANDLERS = Map.of(
            "todos", new TodosHandler(),
            "posts", new PostsHandler(),
            "users", new UsersHandler());

    private final Scanner scanner = new Scanner(System.in);
    private final ApiClient apiClient = new ApiClient(RESOURCES.get("todos"), "todos");
    private final Map<String, Command> commands = new HashMap<>();

    public ConsoleApp() {
        register(new GetAllCommand(apiClient));
        register(new GetCommand(apiClient, HANDLERS));
        register(new PostCommand(apiClient, HANDLERS));
        register(new PutCommand(apiClient, HANDLERS));
        register(new DeleteCommand(apiClient));
        register(new SelectCommand(apiClient, RESOURCES));
    }

    private void register(Command command) {
        commands.put(command.getName(), command);
    }

    public void run() {
        while (true) {
            System.out.println("Resources: " + String.join(", ", RESOURCES.keySet()));
            System.out.println(
                    "Commands:  get-all | get <id> | post | put <id> | delete <id> | select <resource> | exit");
            System.out.println();
            System.out.print("[" + apiClient.getResourceName() + "] > ");
            String line = scanner.nextLine().trim();

            if (line.isEmpty())
                continue;

            String[] parts = line.split("\\s+", 2);
            String name = parts[0].toLowerCase();
            String[] args = parts.length > 1 ? parts[1].split("\\s+") : new String[0];

            if ("exit".equals(name)) {
                System.out.println("Goodbye!");
                break;
            }

            Command command = commands.get(name);
            if (command == null) {
                System.out.println("Unknown command: " + name);
            } else {
                command.execute(args, scanner);
            }
            System.out.println();
        }
    }
}

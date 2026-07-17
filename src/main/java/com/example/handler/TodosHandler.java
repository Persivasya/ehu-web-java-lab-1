package com.example.handler;

import com.example.json.JsonUtils;
import com.example.model.Todo;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class TodosHandler implements ResourceHandler {

    @Override
    public Optional<String> parseGetByIdResponse(String json) {
        try {
            Todo todo = JsonUtils.getMapper().readValue(json, Todo.class);
            return Optional.of(todo.toString());
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public String buildPostBody(Scanner scanner) {
        return readFields(scanner);
    }

    @Override
    public String buildPutBody(Scanner scanner) {
        return readFields(scanner);
    }

    private String readFields(Scanner scanner) {
        Map<String, Object> body = new LinkedHashMap<>();
        System.out.print("userId: ");
        body.put("userId", Integer.parseInt(scanner.nextLine()));
        System.out.print("title: ");
        body.put("title", scanner.nextLine());
        System.out.print("completed (true/false): ");
        body.put("completed", Boolean.parseBoolean(scanner.nextLine()));
        try {
            return JsonUtils.getMapper().writeValueAsString(body);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

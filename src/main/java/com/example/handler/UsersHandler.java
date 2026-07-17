package com.example.handler;

import com.example.json.JsonUtils;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class UsersHandler implements ResourceHandler {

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
        System.out.print("name: ");
        body.put("name", scanner.nextLine());
        System.out.print("username: ");
        body.put("username", scanner.nextLine());
        System.out.print("email: ");
        body.put("email", scanner.nextLine());
        System.out.print("phone: ");
        body.put("phone", scanner.nextLine());
        System.out.print("website: ");
        body.put("website", scanner.nextLine());
        try {
            return JsonUtils.getMapper().writeValueAsString(body);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

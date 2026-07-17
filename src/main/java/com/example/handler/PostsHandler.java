package com.example.handler;

import com.example.json.JsonUtils;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class PostsHandler implements ResourceHandler {

    @Override
    public String buildPostBody(Scanner scanner) {
        Map<String, Object> body = new LinkedHashMap<>();
        System.out.print("userId: ");
        body.put("userId", Integer.parseInt(scanner.nextLine()));
        System.out.print("title: ");
        body.put("title", scanner.nextLine());
        System.out.print("body: ");
        body.put("body", scanner.nextLine());
        try {
            return JsonUtils.getMapper().writeValueAsString(body);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean supportsPut() {
        return false;
    }
}

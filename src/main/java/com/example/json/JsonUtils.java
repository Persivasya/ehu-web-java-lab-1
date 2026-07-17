package com.example.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.text.SimpleDateFormat;

public class JsonUtils {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .setDateFormat(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"));

    public static String prettyPrint(String json) {
        if (json == null || json.isBlank())
            return "";
        try {
            Object obj = MAPPER.readValue(json, Object.class);
            return MAPPER.writeValueAsString(obj);
        } catch (Exception e) {
            return json;
        }
    }

    public static ObjectMapper getMapper() {
        return MAPPER;
    }
}

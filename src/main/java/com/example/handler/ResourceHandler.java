package com.example.handler;

import java.util.Optional;
import java.util.Scanner;

public interface ResourceHandler {
    String buildPostBody(Scanner scanner);

    default Optional<String> parseGetByIdResponse(String json) {
        return Optional.empty();
    }

    default boolean supportsPut() {
        return true;
    }

    default String buildPutBody(Scanner scanner) {
        throw new UnsupportedOperationException("PUT not supported for this resource");
    }
}

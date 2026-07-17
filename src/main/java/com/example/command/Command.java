package com.example.command;

import java.util.Scanner;

public interface Command {
    String getName();

    void execute(String[] args, Scanner scanner);
}

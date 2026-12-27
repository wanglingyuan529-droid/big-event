package com.example.demo.service;

public interface UserService {
    boolean register(String username, String password);

    String login(String username, String password);
}

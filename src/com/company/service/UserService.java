package com.company.service;

import com.company.model.User;
import com.company.util.StringUtils;

public class UserService {
    public User createUser(String username, String email) {
        System.out.println("Criando usuário: " + StringUtils.capitalize(username));
        return new User(username, email);
    }
    
    public void displayUserInfo(User user) {
        System.out.println("Informações do usuário:");
        System.out.println("  Nome: " + user.getUsername());
        System.out.println("  Email: " + user.getEmail());
    }
}
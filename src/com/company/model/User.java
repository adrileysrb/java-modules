package com.company.model;

import com.company.util.StringUtils;

public class User {
    private String username;
    private String email;
    
    public User(String username, String email) {
        this.username = StringUtils.capitalize(username);
        this.email = email;
    }
    
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    
    @Override
    public String toString() {
        return "User: " + username + " <" + email + ">";
    }
}
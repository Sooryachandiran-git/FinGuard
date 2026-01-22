package com.fintech.monitoring.Model;

public class UserModel {
    private String userName;
    private String role;  // "Employee" or "Manager"

    public UserModel(String userName, String role) {
        this.userName = userName;
        this.role = role;
    }

    public String getUserName() {
        return userName;
    }

    public String getRole() {
        return role;
    }
}
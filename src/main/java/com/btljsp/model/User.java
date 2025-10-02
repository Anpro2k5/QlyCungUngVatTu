package com.btljsp.model;

public class User {
    private int id;              // map từ cột user_id
    private int nhanvienId;
    private String username;
    private String password;
    private String role;

    public User() {}

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getNhanvienId() {
        return nhanvienId;
    }
    public void setNhanvienId(int nhanvienId) {
        this.nhanvienId = nhanvienId;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}

package com.model;

public class User {
    private int userId;
    private String username;
    private String password;
    private String roles;
    private Boolean isActive;
    private Technicians technician;
    public User() {
    }
    public User(int userId, String username, String password, String roles, Boolean isActive, Technicians technician) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.roles = roles;
        this.isActive = isActive;
        this.technician = technician;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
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
    public String getRoles() {
        return roles;
    }
    public void setRoles(String roles) {
        this.roles = roles;
    }
    public Boolean getIsActive() {
        return isActive;
    }
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    public Technicians getTechnician() {
        return technician;
    }
    public void setTechnician(Technicians technician) {
        this.technician = technician;
    }
    @Override
    public String toString() {
        return "User [userId=" + userId + ", username=" + username + ", password=" + password + ", roles=" + roles
                + ", isActive=" + isActive + ", technician=" + technician + "]";
    }
    
}

package com.dao;

import com.enums.Role;

public interface AuthDao {
    Role login(String username, String password);
    void signup(String username, String password, Role role);
}
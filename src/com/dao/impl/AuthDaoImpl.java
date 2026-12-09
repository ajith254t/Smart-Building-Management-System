package com.dao.impl;

import com.dao.AuthDao;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.exception.RegistrationException;
import com.repository.AuthRepository;

public class AuthDaoImpl implements AuthDao {

    private final AuthRepository authRepository;

    public AuthDaoImpl(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    @Override
    public Role login(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isEmpty()) {
            throw new InvalidCredentialsException("Username and password are required");
        }
        return authRepository.login(username.trim(), password);
    }
    @Override
    public void signUp(String username, String password, Role role) {
        if (username == null || username.isBlank()) {
            throw new RegistrationException("Username cannot be empty");
        }
        if (password == null || password.length() < 4) {
            throw new RegistrationException("Password must be at least 4 characters");
        }
        if (role == null) {
            throw new RegistrationException("Role must be ADMIN or TECHNICIAN");
        }
        authRepository.signUp(username.trim(), password, role);
    }

}
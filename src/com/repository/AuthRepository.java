package com.repository;

import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.exception.RegistrationException;
import com.utility.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class AuthRepository {

    public Role login(String username, String password) {
        String sql = "{CALL login(?, ?, ?)}";

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, username);
            cs.setString(2, password);
            cs.registerOutParameter(3, Types.VARCHAR);

            cs.execute();

            String roleValue = cs.getString(3);
            if (roleValue == null || roleValue.isBlank()) {
                throw new InvalidCredentialsException("Invalid credentials");
            }

            return Role.valueOf(roleValue.trim().toUpperCase());

        } catch (SQLException e) {
            throw new InvalidCredentialsException(e.getMessage());
        }
    }
    public void signup(String username, String password, Role role) {
        String sql = "{CALL signup(?, ?, ?)}";

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, username);
            cs.setString(2, password);
            cs.setString(3, role.name());

            cs.execute();

        } catch (SQLException e) {
            throw new RegistrationException(e.getMessage());
        }
    }
}
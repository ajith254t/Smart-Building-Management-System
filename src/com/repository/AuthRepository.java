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

            String roleStr = cs.getString(3);
            if (roleStr == null || roleStr.isBlank()) {
                throw new InvalidCredentialsException("Invalid credentials");
            }

            return Role.valueOf(roleStr.trim().toUpperCase());

        } catch (SQLException e) {
            throw new InvalidCredentialsException(e.getMessage());
        }
    }
    public void signUp(String username, String password, Role role) {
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
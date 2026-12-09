package com.repository;

import com.utility.DBConnection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class AlertRepository {

    public void raiseAlert(int deviceId, String message) {
        String sql = "{CALL raise_alert(?, ?)}";

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, deviceId);
            cs.setString(2, message);
            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
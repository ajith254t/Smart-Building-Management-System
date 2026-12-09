package com.repository;

import com.utility.DBConnection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class WorkOrderRepository {

    public void assignWorkOrder(int alertId, int technicianId, String issueDesc) {
        String sql = "{CALL assign_work_order(?, ?, ?)}";

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, alertId);
            cs.setInt(2, technicianId);

            if (issueDesc == null || issueDesc.isBlank()) {
                cs.setNull(3, Types.VARCHAR);
            } else {
                cs.setString(3, issueDesc.trim());
            }

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
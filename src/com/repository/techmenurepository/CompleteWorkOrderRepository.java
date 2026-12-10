package com.repository.techmenurepository;

import com.utility.DBConnection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class CompleteWorkOrderRepository {

    public void completeWorkOrder(int orderId, int technicianId) {
        String sql = "{CALL complete_work_order(?, ?)}";

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, orderId);
            cs.setInt(2, technicianId);
            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
package com.repository.techmenurepository;

import com.utility.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ViewAssignedWorkRepository {

    public static class AssignedWorkRow {
        public final int orderId;
        public final int deviceId;
        public final String deviceName;
        public final String issueDesc;
        public final String status;
        public final Timestamp createdAt;

        public AssignedWorkRow(int orderId, int deviceId, String deviceName,
                               String issueDesc, String status, Timestamp createdAt) {
            this.orderId = orderId;
            this.deviceId = deviceId;
            this.deviceName = deviceName;
            this.issueDesc = issueDesc;
            this.status = status;
            this.createdAt = createdAt;
        }
    }

    public int findTechnicianIdByUsername(String username) {
        String sql = """
                SELECT technicians_technician_id
                FROM user
                WHERE username = ?
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new RuntimeException("User not found: " + username);
                }
                int techId = rs.getInt("technicians_technician_id");
                if (rs.wasNull() || techId <= 0) {
                    throw new RuntimeException("No technician profile linked to user: " + username);
                }
                return techId;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public List<AssignedWorkRow> findAssignedWork(int technicianId) {
        String sql = """
                SELECT wo.order_id,
                       wo.device_id,
                       d.name AS device_name,
                       wo.issue_desc,
                       wo.status,
                       wo.created_at
                FROM work_orders wo
                LEFT JOIN devices d ON d.device_id = wo.device_id
                WHERE wo.technician_id = ?
                  AND wo.status = 'ASSIGNED'
                  AND wo.closed_at IS NULL
                ORDER BY wo.order_id
                """;

        List<AssignedWorkRow> rows = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, technicianId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String devName = rs.getString("device_name");
                    rows.add(new AssignedWorkRow(
                            rs.getInt("order_id"),
                            rs.getInt("device_id"),
                            devName != null ? devName : "Unknown Device",
                            rs.getString("issue_desc"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at")
                    ));
                }
            }
            return rows;

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
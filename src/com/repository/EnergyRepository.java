package com.repository;

import com.utility.DBConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EnergyRepository {

    public void printAllBuildingsEnergy() {
        String sql = """
                SELECT b.building_id,
                       b.name,
                       b.location,
                       COALESCE(SUM(sr.energy_kwh), 0) AS total_kwh
                FROM buildings b
                LEFT JOIN zones z ON z.building_id = b.building_id
                LEFT JOIN devices d ON d.zone_id = z.zone_id
                LEFT JOIN sensor_readings sr ON sr.device_id = d.device_id
                GROUP BY b.building_id, b.name, b.location
                ORDER BY b.building_id
                """;

        BigDecimal grandTotal = BigDecimal.ZERO;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            IO.println("=== All Buildings Energy Summary ===");
            while (rs.next()) {
                int id = rs.getInt("building_id");
                String name = rs.getString("name");
                String location = rs.getString("location");
                BigDecimal totalKwh = rs.getBigDecimal("total_kwh");
                grandTotal = grandTotal.add(totalKwh);

                IO.println("Building #" + id + " | " + name + " (" + location + ") -> " + totalKwh + " kWh");
            }
            IO.println("------------------------------------");
            IO.println("Grand Total Across All Buildings: " + grandTotal + " kWh");

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void printBuildingEnergyById(int buildingId) {
        String buildingSql = """
                SELECT b.building_id,
                       b.name,
                       b.location,
                       COALESCE(SUM(sr.energy_kwh), 0) AS total_kwh
                FROM buildings b
                LEFT JOIN zones z ON z.building_id = b.building_id
                LEFT JOIN devices d ON d.zone_id = z.zone_id
                LEFT JOIN sensor_readings sr ON sr.device_id = d.device_id
                WHERE b.building_id = ?
                GROUP BY b.building_id, b.name, b.location
                """;

        String zoneBreakdownSql = """
                SELECT z.zone_id,
                       z.name,
                       COALESCE(SUM(sr.energy_kwh), 0) AS zone_kwh
                FROM zones z
                LEFT JOIN devices d ON d.zone_id = z.zone_id
                LEFT JOIN sensor_readings sr ON sr.device_id = d.device_id
                WHERE z.building_id = ?
                GROUP BY z.zone_id, z.name
                ORDER BY z.zone_id
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(buildingSql)) {

            ps.setInt(1, buildingId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new RuntimeException("Building not found with ID: " + buildingId);
                }

                String name = rs.getString("name");
                String location = rs.getString("location");
                BigDecimal totalKwh = rs.getBigDecimal("total_kwh");

                IO.println("=== Building Energy Report ===");
                IO.println("Building: #" + buildingId + " - " + name + " (" + location + ")");
                IO.println("Total Energy: " + totalKwh + " kWh");
            }

            try (PreparedStatement zps = con.prepareStatement(zoneBreakdownSql)) {
                zps.setInt(1, buildingId);
                try (ResultSet zrs = zps.executeQuery()) {
                    IO.println("Zones in this building:");
                    while (zrs.next()) {
                        IO.println("  - Zone #" + zrs.getInt("zone_id")
                                + " (" + zrs.getString("name") + "): "
                                + zrs.getBigDecimal("zone_kwh") + " kWh");
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void printAllZonesEnergy() {
        String sql = """
                SELECT z.zone_id,
                       z.name AS zone_name,
                       b.name AS building_name,
                       COALESCE(SUM(sr.energy_kwh), 0) AS total_kwh
                FROM zones z
                JOIN buildings b ON b.building_id = z.building_id
                LEFT JOIN devices d ON d.zone_id = z.zone_id
                LEFT JOIN sensor_readings sr ON sr.device_id = d.device_id
                GROUP BY z.zone_id, z.name, b.name
                ORDER BY z.zone_id
                """;

        BigDecimal grandTotal = BigDecimal.ZERO;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            IO.println("=== All Zones Energy Summary ===");
            while (rs.next()) {
                int zoneId = rs.getInt("zone_id");
                String zoneName = rs.getString("zone_name");
                String buildingName = rs.getString("building_name");
                BigDecimal totalKwh = rs.getBigDecimal("total_kwh");
                grandTotal = grandTotal.add(totalKwh);

                IO.println("Zone #" + zoneId + " | " + zoneName + " [Building: " + buildingName + "] -> " + totalKwh + " kWh");
            }
            IO.println("--------------------------------");
            IO.println("Grand Total Across All Zones: " + grandTotal + " kWh");

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void printZoneEnergyById(int zoneId) {
        String sql = """
                SELECT z.zone_id,
                       z.name AS zone_name,
                       b.name AS building_name,
                       COALESCE(SUM(sr.energy_kwh), 0) AS total_kwh
                FROM zones z
                JOIN buildings b ON b.building_id = z.building_id
                LEFT JOIN devices d ON d.zone_id = z.zone_id
                LEFT JOIN sensor_readings sr ON sr.device_id = d.device_id
                WHERE z.zone_id = ?
                GROUP BY z.zone_id, z.name, b.name
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, zoneId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new RuntimeException("Zone not found with ID: " + zoneId);
                }

                IO.println("=== Zone Energy Report ===");
                IO.println("Zone: #" + zoneId + " - " + rs.getString("zone_name")
                        + " (Building: " + rs.getString("building_name") + ")");
                IO.println("Total Energy: " + rs.getBigDecimal("total_kwh") + " kWh");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
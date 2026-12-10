package com.repository;

import com.model.Devices;
import com.model.Zones;
import com.utility.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeviceRepository {

    public List<Devices> findAllDevices() {
        String sql = """
                SELECT d.device_id,
                       d.zone_id,
                       d.name,
                       d.device_type,
                       d.status,
                       z.name AS zone_name,
                       z.building_id,
                       z.tariff_per_kwh
                FROM devices d
                LEFT JOIN zones z ON z.zone_id = d.zone_id
                ORDER BY d.device_id
                """;

        List<Devices> devicesList = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Zones zone = new Zones();
                zone.setZoneId(rs.getInt("zone_id"));
                zone.setBuildingId(rs.getInt("building_id"));
                zone.setName(rs.getString("zone_name"));
                zone.setTariffPerKwh(rs.getBigDecimal("tariff_per_kwh"));

                Devices device = new Devices();
                device.setDeviceId(rs.getInt("device_id"));
                device.setName(rs.getString("name"));
                device.setDeviceType(rs.getString("device_type"));
                device.setStatus(rs.getString("status"));
                device.setZone(zone);

                devicesList.add(device);
            }

            return devicesList;

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
package com.repository;

import com.utility.DBConnection;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class SensorReadingRepository {

    public boolean logSensorReading(int deviceId, BigDecimal metricType, BigDecimal energyKwh) {
        String sql = "{CALL log_sensor_reading(?, ?, ?, ?)}";

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, deviceId);
            cs.setBigDecimal(2, metricType);
            cs.setBigDecimal(3, energyKwh);
            cs.registerOutParameter(4, Types.TINYINT);

            cs.execute();

            return cs.getInt(4) == 1;

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
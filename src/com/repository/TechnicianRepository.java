package com.repository;

import com.model.Technicians;
import com.utility.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TechnicianRepository {

    public List<Technicians> findAllTechnicians() {
        String sql = """
                SELECT technician_id,
                       name,
                       specialty,
                       available
                FROM technicians
                ORDER BY technician_id
                """;

        List<Technicians> techniciansList = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Technicians tech = new Technicians();
                tech.setTechnicianId(rs.getInt("technician_id"));
                tech.setName(rs.getString("name"));
                tech.setSpecialty(rs.getString("specialty"));
                tech.setAvailable(rs.getBoolean("available"));

                techniciansList.add(tech);
            }

            return techniciansList;

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
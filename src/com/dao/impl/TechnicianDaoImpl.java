package com.dao.impl;

import com.dao.TechnicianDao;
import com.model.Technicians;
import com.repository.TechnicianRepository;
import java.util.List;

public class TechnicianDaoImpl implements TechnicianDao {

    private final TechnicianRepository technicianRepository;

    public TechnicianDaoImpl(TechnicianRepository technicianRepository) {
        this.technicianRepository = technicianRepository;
    }

    @Override
    public List<Technicians> getAllTechnicians() {
        return technicianRepository.findAllTechnicians();
    }
}
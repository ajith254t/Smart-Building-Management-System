package com.dao.impl;

import com.dao.ViewAssignedWorkDao;
import com.repository.techmenurepository.ViewAssignedWorkRepository;
import com.repository.techmenurepository.ViewAssignedWorkRepository.AssignedWorkRow;
import java.util.List;

public class ViewAssignedWorkDaoImpl implements ViewAssignedWorkDao {

    private final ViewAssignedWorkRepository viewAssignedWorkRepository;

    public ViewAssignedWorkDaoImpl(ViewAssignedWorkRepository viewAssignedWorkRepository) {
        this.viewAssignedWorkRepository = viewAssignedWorkRepository;
    }

    @Override
    public int resolveTechnicianId(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }
        return viewAssignedWorkRepository.findTechnicianIdByUsername(username.trim());
    }

    @Override
    public List<AssignedWorkRow> viewAssignedWork(int technicianId) {
        if (technicianId <= 0) {
            throw new IllegalArgumentException("Technician ID must be positive");
        }
        return viewAssignedWorkRepository.findAssignedWork(technicianId);
    }
}
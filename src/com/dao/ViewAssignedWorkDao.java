package com.dao;

import com.repository.techmenurepository.ViewAssignedWorkRepository.AssignedWorkRow;
import java.util.List;

public interface ViewAssignedWorkDao {
    int resolveTechnicianId(String username);
    List<AssignedWorkRow> viewAssignedWork(int technicianId);
}
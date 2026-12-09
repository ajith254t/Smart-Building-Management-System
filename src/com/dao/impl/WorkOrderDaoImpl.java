package com.dao.impl;

import com.dao.WorkOrderDao;
import com.repository.WorkOrderRepository;

public class WorkOrderDaoImpl implements WorkOrderDao {

    private final WorkOrderRepository workOrderRepository;

    public WorkOrderDaoImpl(WorkOrderRepository workOrderRepository) {
        this.workOrderRepository = workOrderRepository;
    }

    @Override
    public void assignWorkOrder(int alertId, int technicianId, String issueDesc) {
        if (alertId <= 0) {
            throw new IllegalArgumentException("Alert ID must be positive");
        }
        if (technicianId <= 0) {
            throw new IllegalArgumentException("Technician ID must be positive");
        }
        workOrderRepository.assignWorkOrder(alertId, technicianId, issueDesc);
    }
}
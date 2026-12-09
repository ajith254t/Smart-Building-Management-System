package com.dao;

public interface WorkOrderDao {
    void assignWorkOrder(int alertId, int technicianId, String issueDesc);
}
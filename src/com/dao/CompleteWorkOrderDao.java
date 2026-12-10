package com.dao;

public interface CompleteWorkOrderDao {
    void completeWorkOrder(int orderId, int technicianId);
}
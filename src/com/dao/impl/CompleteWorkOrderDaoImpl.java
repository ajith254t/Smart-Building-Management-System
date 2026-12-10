package com.dao.impl;

import com.dao.CompleteWorkOrderDao;
import com.repository.techmenurepository.CompleteWorkOrderRepository;

public class CompleteWorkOrderDaoImpl implements CompleteWorkOrderDao {

    private final CompleteWorkOrderRepository completeWorkOrderRepository;

    public CompleteWorkOrderDaoImpl(CompleteWorkOrderRepository completeWorkOrderRepository) {
        this.completeWorkOrderRepository = completeWorkOrderRepository;
    }

    @Override
    public void completeWorkOrder(int orderId, int technicianId) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("Order ID must be positive");
        }
        if (technicianId <= 0) {
            throw new IllegalArgumentException("Technician ID must be positive");
        }
        completeWorkOrderRepository.completeWorkOrder(orderId, technicianId);
    }
}
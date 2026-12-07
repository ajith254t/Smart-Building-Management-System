package com.model;
import java.sql.Timestamp;
public class WorkOrders {
   private int orderId;
    private String issueDesc;
    private String status;
    private Timestamp createdAt;
    private Timestamp closedAt; 
    private Devices device;
    private Technicians technician;
    public WorkOrders() {
    }
    public WorkOrders(int orderId, int deviceId, Integer technicianId, String issueDesc, String status,
            Timestamp createdAt, Timestamp closedAt, Devices device, Technicians technician) {
        this.orderId = orderId;
        this.issueDesc = issueDesc;
        this.status = status;
        this.createdAt = createdAt;
        this.closedAt = closedAt;
        this.device = device;
        this.technician = technician;
    }
    
    @Override
    public String toString() {
        return "WorkOrders [orderId=" + orderId 
                + ", issueDesc=" + issueDesc + ", status=" + status + ", createdAt=" + createdAt + ", closedAt="
                + closedAt + ", device=" + device + ", technician=" + technician + "]";
    }
    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    public String getIssueDesc() {
        return issueDesc;
    }
    public void setIssueDesc(String issueDesc) {
        this.issueDesc = issueDesc;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    public Timestamp getClosedAt() {
        return closedAt;
    }
    public void setClosedAt(Timestamp closedAt) {
        this.closedAt = closedAt;
    }
    public Devices getDevice() {
        return device;
    }
    public void setDevice(Devices device) {
        this.device = device;
    }
    public Technicians getTechnician() {
        return technician;
    }
    public void setTechnician(Technicians technician) {
        this.technician = technician;
    }
    
    
}

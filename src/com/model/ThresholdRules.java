package com.model;

import java.math.BigDecimal;

public class ThresholdRules {
    private int ruleId;
    private String metricType;
    private BigDecimal minValue;
    private BigDecimal maxValue;
    private Devices device;
    public ThresholdRules() {
    }
    public ThresholdRules(int ruleId, int deviceId, String metricType, BigDecimal minValue, BigDecimal maxValue,
            Devices device) {
        this.ruleId = ruleId;
        this.metricType = metricType;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.device = device;
    }
    public int getRuleId() {
        return ruleId;
    }
    public void setRuleId(int ruleId) {
        this.ruleId = ruleId;
    }
    
    public String getMetricType() {
        return metricType;
    }
    public void setMetricType(String metricType) {
        this.metricType = metricType;
    }
    public BigDecimal getMinValue() {
        return minValue;
    }
    public void setMinValue(BigDecimal minValue) {
        this.minValue = minValue;
    }
    public BigDecimal getMaxValue() {
        return maxValue;
    }
    public void setMaxValue(BigDecimal maxValue) {
        this.maxValue = maxValue;
    }
    public Devices getDevice() {
        return device;
    }
    public void setDevice(Devices device) {
        this.device = device;
    }
    @Override
    public String toString() {
        return "ThresholdRules [ruleId=" + ruleId +  ", metricType=" + metricType
                + ", minValue=" + minValue + ", maxValue=" + maxValue + ", device=" + device + "]";
    }
    
}

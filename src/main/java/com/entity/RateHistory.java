package com.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rate_history")
public class RateHistory {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rate_history_id")
    private Integer rateHistoryId;

    @Column(name = "flower_id")
    private Integer flowerId;

    @Column(name = "changed_date")
    private LocalDate changedDate;

    @Column(name = "new_rate")
    private Double newRate;
    
    
    public RateHistory() {
    }

    public Integer getRateHistoryId() {
        return rateHistoryId;
    }

    public void setRateHistoryId(Integer rateHistoryId) {
        this.rateHistoryId = rateHistoryId;
    }

    public Integer getFlowerId() {
        return flowerId;
    }
    public void setFlowerId(Integer flowerId) {
        this.flowerId = flowerId;
    }

    public LocalDate getChangedDate() {
        return changedDate;
    }

    public void setChangedDate(LocalDate changedDate) {
        this.changedDate = changedDate;
    }

    public Double getNewRate() {
        return newRate;
    }
    public void setNewRate(Double newRate) {
        this.newRate = newRate;
    }  
    
}

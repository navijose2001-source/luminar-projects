package com.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "FlowerRate")
public class FlowerStock {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flower_rate_id")
    private Integer flowerRateId;

    @Column(name = "date_flower_rate")
    private LocalDate dateFlowerRate;

    @Column(name = "flower_rate")
    private Double flowerRate;
    
    public FlowerStock() {
    	
    }
    public Integer getFlowerRateId() {
        return flowerRateId;
    }

    public void setFlowerRateId(Integer flowerRateId) {
        this.flowerRateId = flowerRateId;
    }

    public LocalDate getDateFlowerRate() {
        return dateFlowerRate;
    }

    public void setDateFlowerRate(LocalDate dateFlowerRate) {
        this.dateFlowerRate = dateFlowerRate;
    }
    public Double getFlowerRate() {
        return flowerRate;
    }

    public void setFlowerRate(Double flowerRate) {
        this.flowerRate = flowerRate;
    }
}



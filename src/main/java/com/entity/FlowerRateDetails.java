package com.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="flower_rate_detailes")
public class FlowerRateDetails {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="flower_rateid")
	private Integer flowerRateId;
     
	@Column(name="date_flower_rate")
	private LocalDate dateFlowerRate;

	@Column(name="flower_rate")
	private double flowerRate;

	
     
	public Integer getFlowerRateId() {
		return flowerRateId;
	}
	public void setFlowerRateId(Integer flowerRateId) {
		this.flowerRateId=flowerRateId;
	}
	public LocalDate getDate() {
		return dateFlowerRate;
	}
	public void setDate(LocalDate date) {
		this.dateFlowerRate=dateFlowerRate;
	}
	public double getFlowerRate() {
		return flowerRate;
	}
	public void setFlowerRate(double flowerRate) {
		this.flowerRate=flowerRate;
	}
}

package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="flower")
public class Flower {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="flower_Id")
	private Integer flowerId;
	
	@Column(name="flower_name")
	private String flowerName;
	
	@Column(name="flower_type")
	private String flowerType;
	
	@Column(name="discription")
	private String discription;
	
	@Column(name="unit")
	private String unit;
	
	@Column(name="status")
	private Boolean status;
	
	public Integer getFlowerId() {
		return flowerId;			
		}
		public void setflowerId(Integer flowerId) {
			this.flowerId=flowerId;
		}
		public String getFlowerName(String flowerName) {
			return flowerName;
		}
		public void setFlowerName(String flowerName) {
			this.flowerName=flowerName;
			
		}
		public String getFlowerType(String flowerType) {
			return flowerType;
		}
		public void setFlowerType(String flowerType) {
			this.flowerType=flowerType;
		}
		public String getDiscription() {
			return discription;
		}
		public void setDiscription(String description) {
			this.discription=discription;
		}
		public String getUnit() {
			return unit;
		}
		public void setUnit(String unit) {
		this.unit=unit;
		}
		public Boolean getStatus() {
			return status;
		}
		public void setStatus(Boolean status) {
			this.status=status;
		}
	}
	
	
	
	


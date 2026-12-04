package com.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sales_detailes")
public class SaleDetails {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "sale_id")
	    private Integer saleId;

	    @Column(name = "customer_id")
	    private Integer customerId;

	    @Column(name = "bill_no")
	    private String billNo;

	    @Column(name = "sale_date")
	    private LocalDate saleDate;
	    @Column(name = "sale_total_amount")
	    private double saleTotalAmount;
	    
	    public SaleDetails() {
	    }

	    public Integer getSaleId() {
	        return saleId;
	    }

	    public void setSaleId(Integer saleId) {
	        this.saleId = saleId;
	    }

	    public Integer getCustomerId() {
	        return customerId;
	    }
	    public void setCustomerId(Integer customerId) {
	        this.customerId = customerId;
	    }

	    public String getBillNo() {
	        return billNo;
	    }

	    public void setBillNo(String billNo) {
	        this.billNo = billNo;
	    }
	    public LocalDate getSaleDate() {
	        return saleDate;
	    }

	    public void setSaleDate(LocalDate saleDate) {
	        this.saleDate = saleDate;
	    }

	    public double getSaleTotalAmount() {
	        return saleTotalAmount;
	    }
	    public void setSaleTotalAmount(double saleTotalAmount) {
	        this.saleTotalAmount = saleTotalAmount;
	    }
}


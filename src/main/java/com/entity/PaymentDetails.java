package com.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment_details")
public class PaymentDetails {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "payment_id")
	    private Integer paymentId;
	  
	  @Column(name = "sale_id")
	    private Integer saleId;

	    @Column(name = "payment_mode")
	    private String paymentMode;

	    @Column(name = "payment_date")
	    private LocalDate paymentDate;
	    
	    public PaymentDetails() {
	    }
	   public Integer getPaymentId() {
	        return paymentId;
	    }

	    public void setPaymentId(Integer paymentId) {
	        this.paymentId = paymentId;
	    }

	    public Integer getSaleId() {
	        return saleId;
	    }
	    
	    public void setSaleId(Integer saleId) {
	        this.saleId = saleId;
	    }

	    public String getPaymentMode() {
	        return paymentMode;
	    }

	    public void setPaymentMode(String paymentMode) {
	        this.paymentMode = paymentMode;
	    }
	    public LocalDate getPaymentDate() {
	        return paymentDate;
	    }

	    public void setPaymentDate(LocalDate paymentDate) {
	        this.paymentDate = paymentDate;
	    }
	}
	    
	    


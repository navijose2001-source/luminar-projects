 package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.PaymentDetails;

public interface PaymentDetailsRepository extends JpaRepository<PaymentDetails, Integer>{

}

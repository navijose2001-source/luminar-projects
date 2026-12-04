package com.service;

import java.util.List;

import com.entity.PaymentDetails;

public interface PaymentDetailsService {

	PaymentDetails savePaymentDetails(PaymentDetails paymentDetails);

	List<PaymentDetails> getAllPaymentDetails();

	PaymentDetails getPaymentDetailsById(Integer id);

	PaymentDetails updatePaymentDetails(Integer id, PaymentDetails paymentDetails);

	void deletePaymentDetails(Integer id);

}

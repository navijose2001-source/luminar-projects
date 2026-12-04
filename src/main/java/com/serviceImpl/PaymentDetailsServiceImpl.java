package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.PaymentDetails;
import com.repository.PaymentDetailsRepository;
import com.service.PaymentDetailsService;
@Service
public class PaymentDetailsServiceImpl  implements PaymentDetailsService{
	  @Autowired
	    private PaymentDetailsRepository paymentDetailsRepository;

	    @Override
	    public PaymentDetails savePaymentDetails(PaymentDetails paymentDetails) {
	        return paymentDetailsRepository.save(paymentDetails);
	    }

	    @Override
	    public List<PaymentDetails> getAllPaymentDetails() {
	        return paymentDetailsRepository.findAll();
	    }
	    @Override
	    public PaymentDetails getPaymentDetailsById(Integer id) {
	        return paymentDetailsRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException(
	                        "Payment details not found with id: " + id));
	    }
	    @Override
	    public PaymentDetails updatePaymentDetails(Integer id, PaymentDetails paymentDetails) {

	        PaymentDetails existingPayment = paymentDetailsRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException(
	                        "Payment details not found with id: " + id));


	        return paymentDetailsRepository.save(existingPayment);
	    }
	    @Override
	    public void deletePaymentDetails(Integer id) {
	        paymentDetailsRepository.deleteById(id);
	    }
	    
	   
}

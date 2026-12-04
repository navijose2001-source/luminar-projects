package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.entity.PaymentDetails;
import com.service.PaymentDetailsService;

@Controller

@RequestMapping("/api/payment-details")
public class PaymentDetailsController {
	@Autowired
	private PaymentDetailsService paymentDetailsService;

	@PostMapping
	public PaymentDetails savePaymentDetails(@RequestBody PaymentDetails paymentDetails) {
		return paymentDetailsService.savePaymentDetails(paymentDetails);
	}

	@GetMapping
	public List<PaymentDetails> getAllPaymentDetails() {
		return paymentDetailsService.getAllPaymentDetails();
	}

	@GetMapping("/{id}")
	public PaymentDetails getPaymentDetailsById(@PathVariable Integer id) {
		return paymentDetailsService.getPaymentDetailsById(id);
	}

	@PutMapping("/{id}")
	public PaymentDetails updatePaymentDetails(@PathVariable Integer id, @RequestBody PaymentDetails paymentDetails) {
		return paymentDetailsService.updatePaymentDetails(id, paymentDetails);
	}

	@DeleteMapping("/{id}")
	public String deletePaymentDetails(@PathVariable Integer id) {
		paymentDetailsService.deletePaymentDetails(id);
		return "Payment details deleted successfully!";
	}
}

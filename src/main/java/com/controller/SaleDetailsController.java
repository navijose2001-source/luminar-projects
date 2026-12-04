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
import com.entity.SaleDetails;
import com.service.SaleDetailsService;

@Controller

@RequestMapping("/api/sale-details")
public class SaleDetailsController {

	@Autowired
	private SaleDetailsService saleDetailsService;

	@PostMapping
	public SaleDetails saveSaleDetails(@RequestBody SaleDetails saleDetails) {
		return saleDetailsService.saveSaleDetails(saleDetails);
	}

	@GetMapping
	public List<SaleDetails> getAllSaleDetails() {
		return saleDetailsService.getAllSaleDetails();
	}

	@GetMapping("/{id}")
	public SaleDetails getSaleDetailsById(@PathVariable Integer id) {
		return saleDetailsService.getSaleDetailsById(id);
	}

	@PutMapping("/{id}")
	public SaleDetails updateSaleDetails(@PathVariable Integer id, @RequestBody SaleDetails saleDetails) {
		return saleDetailsService.updateSaleDetails(id, saleDetails);
	}

	@DeleteMapping("/{id}")
	public String deleteSaleDetails(@PathVariable Integer id) {
		saleDetailsService.deleteSaleDetails(id);
		return "Sale details deleted successfully!";
	}
}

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
import com.entity.FlowerRateDetails;
import com.service.FlowerRateDetailsService;

@Controller
@RequestMapping("/api/flower-rate-details")
public class FlowerRateController {

	@Autowired
	private FlowerRateDetailsService flowerRateDetailsService;

	@PostMapping
	public FlowerRateDetails saveFlowerRateDetails(@RequestBody FlowerRateDetails details) {
		return flowerRateDetailsService.saveFlowerRateDetails(details);
	}

	@GetMapping
	public List<FlowerRateDetails> getAllFlowerRateDetails() {
		return flowerRateDetailsService.getAllFlowerRateDetails();
	}

	@GetMapping("/{id}")
	public FlowerRateDetails getFlowerRateDetailsById(@PathVariable Integer id) {
		return flowerRateDetailsService.getFlowerRateDetailsById(id);
	}

	@PutMapping("/{id}")
	public FlowerRateDetails updateFlowerRateDetails(@PathVariable Integer id, @RequestBody FlowerRateDetails details) {
		return flowerRateDetailsService.updateFlowerRateDetails(id, details);
	}

	@DeleteMapping("/{id}")
	public String deleteFlowerRateDetails(@PathVariable Integer id) {
		flowerRateDetailsService.deleteFlowerRateDetails(id);
		return "Flower rate details deleted successfully!";
	}
}

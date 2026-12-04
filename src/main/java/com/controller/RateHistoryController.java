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
import com.entity.RateHistory;
import com.service.RateHistoryService;

@Controller

@RequestMapping("/api/rate-history")
public class RateHistoryController {
	@Autowired
	private RateHistoryService rateHistoryService;

	@PostMapping
	public RateHistory saveRateHistory(@RequestBody RateHistory rateHistory) {
		return rateHistoryService.saveRateHistory(rateHistory);
	}

	@GetMapping
	public List<RateHistory> getAllRateHistory() {
		return rateHistoryService.getAllRateHistory();
	}

	@GetMapping("/{id}")
	public RateHistory getRateHistoryById(@PathVariable Integer id) {
		return rateHistoryService.getRateHistoryById(id);
	}

	@PutMapping("/{id}")
	public RateHistory updateRateHistory(@PathVariable Integer id, @RequestBody RateHistory rateHistory) {
		return rateHistoryService.updateRateHistory(id, rateHistory);
	}

	@DeleteMapping("/{id}")
	public String deleteRateHistory(@PathVariable Integer id) {
		rateHistoryService.deleteRateHistory(id);
		return "Rate history deleted successfully!";
	}

}

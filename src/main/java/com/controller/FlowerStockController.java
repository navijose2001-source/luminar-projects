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
import com.entity.FlowerStock;
import com.service.FlowerStockService;

@Controller

@RequestMapping("/api/flower-stock")
public class FlowerStockController {
	 @Autowired
	    private FlowerStockService flowerStockService;

	  
	    @PostMapping
	    public FlowerStock saveFlowerStock(
	            @RequestBody FlowerStock flowerStock) {
	        return flowerStockService.saveFlowerStock(flowerStock);
	    }
	    @GetMapping
	    public List<FlowerStock> getAllFlowerStocks() {
	        return flowerStockService.getAllFlowerStocks();
	    }

	   
	    @GetMapping("/{id}")
	    public FlowerStock getFlowerStockById(@PathVariable Integer id) {
	        return flowerStockService.getFlowerStockById(id);
	    }
	    @PutMapping("/{id}")
	    public FlowerStock updateFlowerStock(
	            @PathVariable Integer id,
	            @RequestBody FlowerStock flowerStock) {
	        return flowerStockService.updateFlowerStock(id, flowerStock);
	    }

	   
	    @DeleteMapping("/{id}")
	    public String deleteFlowerStock(@PathVariable Integer id) {
	        flowerStockService.deleteFlowerStock(id);
	        return "Flower stock deleted successfully!";
	    }


}

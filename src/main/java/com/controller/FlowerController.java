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
import com.entity.Flower;
import com.service.FlowerService;

@Controller

@RequestMapping("/api/flowers")

public class FlowerController {
	 @Autowired
	    private FlowerService flowerService;

	    
	    @PostMapping
	    public Flower saveFlower(@RequestBody Flower flower) {
	        return flowerService.saveFlower(flower);
	    }
	    @GetMapping
	    public List<Flower> getAllFlowers() {
	        return flowerService.getAllFlowers();
	    }

	  
	    @GetMapping("/{id}")
	    public Flower getFlowerById(@PathVariable Integer id) {
	        return flowerService.getFlowerById(id);
	    }
	    @PutMapping("/{id}")
	    public Flower updateFlower(
	            @PathVariable Integer id,
	            @RequestBody Flower flower) {

	        return flowerService.updateFlower(id, flower);
	    }
	    @DeleteMapping("/{id}")
	    public String deleteFlower(@PathVariable Integer id) {
	        flowerService.deleteFlower(id);
	        return "Flower deleted successfully!";
	    }


}

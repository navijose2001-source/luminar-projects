package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.FlowerRateDetails;
import com.repository.FlowerRateDetailsRepository;
import com.service.FlowerRateDetailsService;
@Service
public class FlowerRateDetailsServiceImpl implements FlowerRateDetailsService{
	 @Autowired
	    private FlowerRateDetailsRepository flowerRateDetailsRepository;

	    @Override
	    public FlowerRateDetails saveFlowerRateDetails(FlowerRateDetails details) {
	        return flowerRateDetailsRepository.save(details);
	    }

	    @Override
	    public List<FlowerRateDetails> getAllFlowerRateDetails() {
	        return flowerRateDetailsRepository.findAll();
	    }
	    @Override
	    public FlowerRateDetails getFlowerRateDetailsById(Integer id) {
	        return flowerRateDetailsRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("Flower rate details not found with id: " + id));
	    }

	    @Override
	    public FlowerRateDetails updateFlowerRateDetails(Integer id, FlowerRateDetails details) {
	    	   FlowerRateDetails existingDetails =
	                   flowerRateDetailsRepository.findById(id)
	                   .orElseThrow(() ->
	                       new RuntimeException("Flower rate details not found with id: " + id));

	           return flowerRateDetailsRepository.save(existingDetails);
	       }
	    @Override
	    public void deleteFlowerRateDetails(Integer id) {
	        flowerRateDetailsRepository.deleteById(id);
	    }
	}
	    


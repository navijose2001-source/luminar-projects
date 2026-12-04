package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Flower;
import com.repository.FlowerRepository;
import com.service.FlowerService;
@Service
public class FlowerServiceImpl implements FlowerService{
	  @Autowired
	    private FlowerRepository flowerRepository;

	    @Override
	    public Flower saveFlower(Flower flower) {
	        return flowerRepository.save(flower);
	    }

	    @Override
	    public List<Flower> getAllFlowers() {
	        return flowerRepository.findAll();
	    }
	    @Override
	    public Flower getFlowerById(Integer id) {
	        return flowerRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("Flower not found with id: " + id));
	    }

	    @Override
	    public Flower updateFlower(Integer id, Flower flower) {

	        Flower existingFlower = flowerRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("Flower not found with id: " + id));
	        return flowerRepository.save(existingFlower);
	    }

	    @Override
	    public void deleteFlower(Integer id) {
	        flowerRepository.deleteById(id);
	    }
	}



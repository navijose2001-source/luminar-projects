package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.FlowerStock;
import com.repository.FlowerStockRepository;
import com.service.FlowerStockService;
@Service
public class FlowerStockServiceImpl implements FlowerStockService{
	 @Autowired
	    private FlowerStockRepository flowerStockRepository;

	    @Override
	    public FlowerStock saveFlowerStock(FlowerStock flowerStock) {
	        return flowerStockRepository.save(flowerStock);
	    }

	    @Override
	    public List<FlowerStock> getAllFlowerStocks() {
	        return flowerStockRepository.findAll();
	    }
	    @Override
	    public FlowerStock getFlowerStockById(Integer id) {
	        return flowerStockRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("Flower stock not found with id: " + id));
	    }

	    @Override
	    public FlowerStock updateFlowerStock(Integer id, FlowerStock flowerStock) {

	        FlowerStock existingStock = flowerStockRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("Flower stock not found with id: " + id));

	        return flowerStockRepository.save(existingStock);
	    }
	    @Override
	    public void deleteFlowerStock(Integer id) {
	        flowerStockRepository.deleteById(id);
	    }

}

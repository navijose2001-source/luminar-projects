package com.service;

import java.util.List;

import com.entity.FlowerStock;

public interface FlowerStockService {

	FlowerStock saveFlowerStock(FlowerStock flowerStock);

	List<FlowerStock> getAllFlowerStocks();

	FlowerStock getFlowerStockById(Integer id);

	FlowerStock updateFlowerStock(Integer id, FlowerStock flowerStock);

	void deleteFlowerStock(Integer id);

}

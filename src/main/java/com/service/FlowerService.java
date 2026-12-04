package com.service;

import java.util.List;

import com.entity.Flower;

public interface FlowerService {

	Flower saveFlower(Flower flower);

	List<Flower> getAllFlowers();

	Flower getFlowerById(Integer id);

	Flower updateFlower(Integer id, Flower flower);

	void deleteFlower(Integer id);

}

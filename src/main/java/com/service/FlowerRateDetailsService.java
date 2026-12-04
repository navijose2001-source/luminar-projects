package com.service;

import java.util.List;

import com.entity.FlowerRateDetails;

public interface FlowerRateDetailsService {

	FlowerRateDetails saveFlowerRateDetails(FlowerRateDetails details);

	List<FlowerRateDetails> getAllFlowerRateDetails();


	FlowerRateDetails getFlowerRateDetailsById(Integer id);

	FlowerRateDetails updateFlowerRateDetails(Integer id, FlowerRateDetails details);

	void deleteFlowerRateDetails(Integer id);

}

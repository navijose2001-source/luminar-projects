package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.RateHistory;

public interface RateHistoryRepository extends JpaRepository<RateHistory, Integer>{
	

}

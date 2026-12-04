package com.service;

import java.util.List;

import com.entity.RateHistory;

public interface RateHistoryService {

	RateHistory saveRateHistory(RateHistory rateHistory);

	List<RateHistory> getAllRateHistory();

	RateHistory getRateHistoryById(Integer id);

	RateHistory updateRateHistory(Integer id, RateHistory rateHistory);

	void deleteRateHistory(Integer id);

}

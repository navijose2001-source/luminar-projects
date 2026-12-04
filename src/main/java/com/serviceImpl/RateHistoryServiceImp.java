package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.RateHistory;
import com.repository.RateHistoryRepository;
import com.service.RateHistoryService;
@Service
public class RateHistoryServiceImp implements  RateHistoryService{
	@Autowired
    private RateHistoryRepository rateHistoryRepository;

    @Override
    public RateHistory saveRateHistory(RateHistory rateHistory) {
        return rateHistoryRepository.save(rateHistory);
    }

    @Override
    public List<RateHistory> getAllRateHistory() {
        return rateHistoryRepository.findAll();
    }
    @Override
    public RateHistory getRateHistoryById(Integer id) {
        return rateHistoryRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Rate history not found with id: " + id));
    }
    @Override
    public RateHistory updateRateHistory(Integer id, RateHistory rateHistory) {

        RateHistory existingRateHistory =
                rateHistoryRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Rate history not found with id: " + id));
        return rateHistoryRepository.save(existingRateHistory);
    }

    @Override
    public void deleteRateHistory(Integer id) {
        rateHistoryRepository.deleteById(id);
    }

}

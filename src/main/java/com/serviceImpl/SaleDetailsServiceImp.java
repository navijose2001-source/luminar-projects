package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.SaleDetails;
import com.repository.SaleDetailsRepository;
import com.service.SaleDetailsService;
@Service
public class SaleDetailsServiceImp implements SaleDetailsService{
	@Autowired
    private SaleDetailsRepository saleDetailsRepository;

    @Override
    public SaleDetails saveSaleDetails(SaleDetails saleDetails) {
        return saleDetailsRepository.save(saleDetails);
    }

    @Override
    public List<SaleDetails> getAllSaleDetails() {
        return saleDetailsRepository.findAll();
    }
    @Override
    public SaleDetails getSaleDetailsById(Integer id) {
        return saleDetailsRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Sale details not found with id: " + id));
    }
    @Override
    public SaleDetails updateSaleDetails(Integer id, SaleDetails saleDetails) {

        SaleDetails existingSaleDetails =
                saleDetailsRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Sale details not found with id: " + id));
        return saleDetailsRepository.save(existingSaleDetails);
    }

    @Override
    public void deleteSaleDetails(Integer id) {
        saleDetailsRepository.deleteById(id);
    }


}

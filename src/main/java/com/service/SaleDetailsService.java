package com.service;

import java.util.List;

import com.entity.SaleDetails;

public interface SaleDetailsService {

	SaleDetails saveSaleDetails(SaleDetails saleDetails);

	List<SaleDetails> getAllSaleDetails();

	SaleDetails getSaleDetailsById(Integer id);

	SaleDetails updateSaleDetails(Integer id, SaleDetails saleDetails);

	void deleteSaleDetails(Integer id);

}

package com.vipul.currency.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import com.vipul.currency.feignclient.FeignClientCode;
import com.vipul.currency.model.CurrencyDetails;
import com.vipul.currency.model.CurrencyRequest;
import com.vipul.currency.repository.CurrencyRepository;

@Service
public class CurrencyService {

	@Autowired
	CurrencyRepository currencyRepository;
    @Autowired
    FeignClientCode feignClientCode;
    @CircuitBreaker(name="currencyExchangeCB",fallbackMethod = "getFallBackDetails")
	public CurrencyDetails currencyConversion(CurrencyRequest currencyRequest) {
		
		double currencyRate=feignClientCode.retriveExchangeValue(currencyRequest.getFromCurrency(), currencyRequest.getToCurrency()).getBody();
		double totalAmount=currencyRequest.getQuantity()*currencyRate;
		
		CurrencyDetails currencyDetails=new CurrencyDetails();
		currencyDetails.setFromCurrency(currencyRequest.getFromCurrency());
		currencyDetails.setToCurrency(currencyRequest.getToCurrency());
		currencyDetails.setQuantity(currencyRequest.getQuantity());
		currencyDetails.setTotalAmount(totalAmount);
		currencyDetails.setCurrencyRate(currencyRate);
		
		
		
		return currencyRepository.save(currencyDetails);
	}
    
    public CurrencyDetails getFallBackDetails(CurrencyRequest currencyRequest ,Throwable t)
    {
//    	CurrencyDetails currencyDetails=new CurrencyDetails();
//		currencyDetails.setFromCurrency(currencyRequest.getFromCurrency());
//		currencyDetails.setToCurrency(currencyRequest.getToCurrency());
//		currencyDetails.setQuantity(currencyRequest.getQuantity());
//		currencyDetails.setTotalAmount(1.0);
//		currencyDetails.setCurrencyRate(1.0);
		
		 throw new RuntimeException("Server is slow,Please try after some time");
    	
    }
   
}

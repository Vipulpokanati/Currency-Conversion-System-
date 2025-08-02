package com.vipul.exchange.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.vipul.exchange.entity.ExchangeEntity;
import com.vipul.exchange.repository.ExchangeRepository;
@Service
public class ExchangeService {
	@Autowired
	ExchangeRepository exchangeRepository;
	@Cacheable(value = "currency-exchange" ,key = "#from+'_'+#to")

	public Double getConversionRate(String from, String to) {
		
		System.out.println("DB/API caller exchange rule");
		Optional<ExchangeEntity> optional=exchangeRepository.findByFromCurrencyAndToCurrency(from, to);
	     if(optional.isPresent())
	     {
	    	 ExchangeEntity exchange=optional.get();
	    	 return exchange.getConversionRate();
	     }
	     else
	     {
	    	 return 0.0;
	     }
		
	}
	

}

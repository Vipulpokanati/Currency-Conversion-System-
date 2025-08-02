package com.vipul.exchange.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.vipul.exchange.service.ExchangeService;

@RestController
@RequestMapping("/api/v1")
public class ExchangeController {

   
	
	@Autowired
	ExchangeService exchangeService;
	
    @GetMapping("/from/{from}/to/{to}")
	public Double getCurrencyInfo(@PathVariable("from") String from,@PathVariable("to") String to)
	{
		double exchange=exchangeService.getConversionRate(from,to);
		
		
			return exchange;
	}
}
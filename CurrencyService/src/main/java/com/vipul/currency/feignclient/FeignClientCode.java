package com.vipul.currency.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ExchangeService", configuration = FeignConfig.class)

public interface FeignClientCode {
	
	 @GetMapping("/api/v1/from/{from}/to/{to}")
		public ResponseEntity<Double> retriveExchangeValue(@PathVariable String from, @PathVariable String to);
		
}
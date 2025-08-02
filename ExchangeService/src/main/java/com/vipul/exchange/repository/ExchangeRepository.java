package com.vipul.exchange.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vipul.exchange.entity.ExchangeEntity;

@Repository
public interface ExchangeRepository extends JpaRepository<ExchangeEntity, Long>{

	Optional<ExchangeEntity> findByFromCurrencyAndToCurrency(String from, String to);

	
	


}
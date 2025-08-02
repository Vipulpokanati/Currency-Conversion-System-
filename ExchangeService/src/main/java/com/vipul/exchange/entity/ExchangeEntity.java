package com.vipul.exchange.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="currency_exchange")
public class ExchangeEntity {
	@Id
	private Long id;
	private String fromCurrency;
	private String toCurrency;	
	private double conversionRate;
}

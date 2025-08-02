package com.vipul.currency.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vipul.currency.model.CurrencyDetails;

@Repository
public interface CurrencyRepository extends JpaRepository<CurrencyDetails, Long> {
    
}

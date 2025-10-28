package com.porto.paineldecontas.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.porto.paineldecontas.web.model.DueDay;


@Repository
public interface DueDayRepository extends JpaRepository<DueDay,String>{
    
    
}

package com.porto.paineldecontas.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.porto.paineldecontas.web.model.StatusConta;


@Repository
public interface StatusContaRepository extends JpaRepository<StatusConta,Long>{
    
    
}

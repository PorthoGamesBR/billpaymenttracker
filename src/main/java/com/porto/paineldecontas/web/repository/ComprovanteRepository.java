package com.porto.paineldecontas.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.porto.paineldecontas.web.model.Comprovante;


@Repository
public interface ComprovanteRepository extends JpaRepository<Comprovante,Long>{
    
    
}

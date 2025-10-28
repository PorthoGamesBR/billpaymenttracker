package com.porto.paineldecontas.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.porto.paineldecontas.web.model.ContaMes;
import java.util.List;


@Repository
public interface ContaMesRepository extends JpaRepository<ContaMes,Long>{

    public List<ContaMes> findByYear(Integer year);
    
    @Query("SELECT cm FROM ContaMes cm WHERE cm.month = :month AND cm.year = :year")
    public List<ContaMes> findByMonthYear(@Param("month") Integer month, @Param("year") Integer year);
    
}

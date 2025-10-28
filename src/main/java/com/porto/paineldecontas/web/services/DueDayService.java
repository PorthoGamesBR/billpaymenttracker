package com.porto.paineldecontas.web.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.porto.paineldecontas.web.model.DueDay;
import com.porto.paineldecontas.web.repository.DueDayRepository;

@Service
public class DueDayService {

    private DueDayRepository dueDayRepository;

    public DueDayService(DueDayRepository cmr) {
        this.dueDayRepository = cmr;
    }

    public Optional<DueDay> getDayByBillName(String name) {
        return dueDayRepository.findById(name);
    }

    
}

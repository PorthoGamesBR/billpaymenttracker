package com.porto.paineldecontas.web.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.porto.paineldecontas.web.dto.CreateContaMesDto;
import com.porto.paineldecontas.web.model.ContaMes;
import com.porto.paineldecontas.web.repository.ContaMesRepository;

@Service
public class ContaMesService {

    private ContaMesRepository contaMesRepository;

    public ContaMesService(ContaMesRepository cmr) {
        this.contaMesRepository = cmr;
    }

    public Optional<ContaMes> getContaById(Long id) {
        return contaMesRepository.findById(id);
    }

    public List<ContaMes> getContas() {
        return contaMesRepository.findAll();
    }

    public List<ContaMes> getContasByMesAno(Integer mes, Integer ano) {
        return contaMesRepository.findByMonthYear(mes, ano);
    }

    public void createConta(CreateContaMesDto createContaMesDto){
        var conta = new ContaMes(createContaMesDto.name(),
        createContaMesDto.month(),
        createContaMesDto.year(), 
        null, 
        createContaMesDto.statusConta(), 
        null);
        
        conta.getStatus().setContaMes(conta);

        contaMesRepository.save(conta);
    }

    public List<ContaMes> getContaMesByAno(Integer ano){
        return contaMesRepository.findByYear(ano);
    }
    
}

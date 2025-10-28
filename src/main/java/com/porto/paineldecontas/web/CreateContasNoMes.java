package com.porto.paineldecontas.web;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.porto.paineldecontas.web.dto.CreateContaMesDto;
import com.porto.paineldecontas.web.model.ContaMes;
import com.porto.paineldecontas.web.model.StatusConta;

import com.porto.paineldecontas.web.services.ContaMesService;

@Component
public class CreateContasNoMes {
    private static final Logger log = LoggerFactory.getLogger(CreateContasNoMes.class);
    private ContaMesService contaMesService;
    private LocalDateTime currentDateTime;
    private String[] contas = {"Cartão BB Visa","Cartão BB Elo","Cartão Nubank", "Enel", "Comgás", "Vivo", "FIES"};

    public CreateContasNoMes(ContaMesService contaMesService) {
        this.contaMesService = contaMesService;
    }

    private Integer getLastMonth() {
        var contas = contaMesService.getContaMesByAno(currentDateTime.getYear());
        contas.sort((final ContaMes c1, final ContaMes c2) -> c1.getMonth().compareTo(c2.getMonth()));
        Integer lastMonth;
        if (contas.size() > 0) lastMonth = contas.get(contas.size()-1).getMonth();
        else lastMonth = currentDateTime.getMonthValue()-1;
        return lastMonth;
    }

    private Boolean isNewMonth(Integer lastMonth) {
        var breakDate = LocalDate.of(currentDateTime.getYear(), lastMonth+1, 20);
        // If the last month is 10, it will only be a new month when we are at the 20/11/2025. 
        // Then last month will be 11 and the next month will be 12
        return breakDate.isBefore(currentDateTime.toLocalDate());
    }

	@Scheduled(fixedRate = 5000)
	public void addContasMes() {
        // Example: If the last month was 9 and we are in 10/10, then the last month should stay 9. 
        // But if it is 20/10, then the last month jumps to 10
        log.info("Running the check for month...");
        currentDateTime = LocalDateTime.now();
        Integer lastMonth = getLastMonth();
        if (isNewMonth(lastMonth)) {
            for(String conta: contas) {
                var currentMonth = lastMonth + 1;
                if (currentMonth == 13) currentMonth = 1;
                var sc = new StatusConta(null, "");
                if (conta.startsWith("Cartão")) sc.setStatus(StatusConta.NomesStatus.A_PAGAR);
                else sc.setStatus(StatusConta.NomesStatus.INDISPONIVEL);
                contaMesService.createConta(new CreateContaMesDto(conta, currentMonth, currentDateTime.getYear(), sc));
            }
        }
	}
}

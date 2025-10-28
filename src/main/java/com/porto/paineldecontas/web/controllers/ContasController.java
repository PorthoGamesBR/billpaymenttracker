package com.porto.paineldecontas.web.controllers;

import java.io.IOException;
import java.nio.file.Files;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.porto.paineldecontas.web.model.Conta;

import com.porto.paineldecontas.web.services.*;

@Controller
public class ContasController {

    List<Conta> contas = new ArrayList<>(); 
    List<Conta> contasUtility = new ArrayList<>();
    List<Conta> contasCartao = new ArrayList<>();

    public ContaMesService contaMesService;
    public ComprovanteService comprovanteService;
    public DueDayService dueDayService;

    public ContasController(ContaMesService contaMesService, ComprovanteService comprovanteService, DueDayService dueDayService) {
        this.contaMesService = contaMesService;
        this.comprovanteService = comprovanteService;
        this.dueDayService = dueDayService;
        var currentDateTime = LocalDateTime.now();
        var contasMes = contaMesService.getContasByMesAno(currentDateTime.getMonthValue(), currentDateTime.getYear());
        // A regra é que se algum dia estiver além do dia 19, é do mes anterior (pois dia 20 o mês vira)
        // NOTE: Ver se vale a pena colocar essa regra em outro lugar. Talvez um ContasService que já faça tudo isso 
        for (var cm: contasMes) {
            var day = dueDayService.getDayByBillName(cm.getName()).get().getDay();
            var month = day <= 19 ? cm.getMonth() : cm.getMonth() - 1;
            contas.add(new Conta(
                cm.getId(), 
                cm.getName(), 
                Date.valueOf(
                    LocalDate.of(
                        cm.getYear(),
                        month, 
                        day)), 
                cm.getStatus().
                getStatus()
            ));
        }

        for(Conta c: contas){
            if (c.getName().startsWith("Cartão")){
                contasCartao.add(c);
            }else{
                contasUtility.add(c);
            }
        }
    }

    @GetMapping("/contas")
    public ModelAndView contas() {
        ModelAndView mv = new ModelAndView("contas");
        mv.addObject("contasUtility", contasUtility);
        mv.addObject("contasCartao", contasCartao);
        return mv;
    }

    @GetMapping(value="/contas/all", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public List<Conta> contasAll() {
        return contas;
    }


    @PostMapping("/contas/pay")
    public ResponseEntity<String> pagarConta(
        @RequestParam(required=true) Long id, 
        @RequestParam(required=true) MultipartFile file
    ) {
        // Checagem para ver se o comprovante é valido
        // Vamos usar um Service para isso
        System.out.println(file.getOriginalFilename());
        var validComprovante = comprovanteService.addComprovante(id, file);
        if (validComprovante.valid()) {
            Conta c = contas.stream().filter(conta -> id.equals(conta.getId())).findFirst().get();
            c.setStatus("Pago");
            return ResponseEntity.ok("Comprovante salvo com sucesso");
        }
        else { return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(validComprovante.message()); }
    }
    

    @GetMapping(value="/contas/prova")
    public ResponseEntity<FileSystemResource> contasProva(@RequestParam(required=true) Long id) throws IOException{
        var comprovante = comprovanteService.getComprovante(id);
        String contentType = Files.probeContentType(comprovante.file().toPath());
        if (contentType == null) {
            contentType = "application/octet-stream"; // fallback
        }
        if (comprovante.valid()) {
             FileSystemResource resource = new FileSystemResource(comprovante.file());
            return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(resource);
        }
        else {
            System.out.println("---ERRO: " + comprovante.message());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).header("error", comprovante.message()).body(null);
        }
    }
}

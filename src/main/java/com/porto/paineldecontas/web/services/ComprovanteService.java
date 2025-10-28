package com.porto.paineldecontas.web.services;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.porto.paineldecontas.web.model.Comprovante;
import com.porto.paineldecontas.web.model.StatusConta;
import com.porto.paineldecontas.web.repository.ComprovanteRepository;
import com.porto.paineldecontas.web.repository.StatusContaRepository;

@Service
public class ComprovanteService {
    public record ValidComprovante(Boolean valid, String message) {}
    public record RespostaComprovante(Boolean valid, File file, String message) {};

    private final String[] validImageFormats = {"image/png", "image/jpg", "image/jpeg"};
    private final String[] validApplicationFormats = {"application/pdf"};

    private StatusContaRepository statusContaRepository;
    private ComprovanteRepository comprovanteRepository;
    private ContaMesService contaMesService;

    public ComprovanteService(StatusContaRepository statusContaRepository,ComprovanteRepository comprovanteRepository,ContaMesService contaMesService) {
        this.statusContaRepository = statusContaRepository;
        this.comprovanteRepository = comprovanteRepository;
        this.contaMesService = contaMesService;
    }
    
    public ValidComprovante addComprovante(Long id, MultipartFile file) {
        // Validate the comprovant
        var valid = false;
        var message = new StringBuilder();
        // NOTE: Ok, this will be hard to do right now since im going to need a module to process images or PDFs, so for now im just going to check if it is a image or pdf
        if (Arrays.asList(validImageFormats).contains(file.getContentType()) || 
            Arrays.asList(validApplicationFormats).contains(file.getContentType())) {
            // Use StatusConta to change it to "Payed"
                var contaOpt = contaMesService.getContaById(id);
                if (contaOpt.isPresent()){
                    var conta = contaOpt.get();
                    var status = conta.getStatus();
                    status.setStatus(StatusConta.NomesStatus.PAGA);
                    // Get path for file saved
                    String appData = System.getenv("APPDATA");
                    File dir = new File(appData, "paineldecontas/comprovantes");
                    if (!dir.exists()) dir.mkdirs();

                    // Use a unique filename (e.g., conta id + original filename)
                    String filename = id + "_" + file.getOriginalFilename();
                    File dest = new File(dir, filename);

                    try {
                        file.transferTo(dest);
                    } catch (IOException e) {
                        message.append("error: Could not save file");
                        return new ValidComprovante(false, message.toString());
                    }

                    String savedPath = dest.getAbsolutePath();
                    var comprovante = new Comprovante(conta, savedPath);

                    statusContaRepository.save(status);
                    comprovanteRepository.save(comprovante);
                    valid = true;
                    message.append("ok");
                }else{
                    message.append(String.format("error: Conta ID %d does not exist", id));
                }
                
            }

        // Return if it was validated or not
        return new ValidComprovante(valid, message.toString());
    }

    public RespostaComprovante getComprovante(Long id) {
        var valid = false;
        var message = new StringBuilder("");
        File comprovante = null;
        var comprovanteRegister = comprovanteRepository.findById(id);

        if (comprovanteRegister.isPresent()) {
            var filePath = comprovanteRegister.get().getPath();
            File file = new File(filePath);
            if (!file.exists()) {
                message.append("error: path " + filePath + " not found");
                return new RespostaComprovante(valid, comprovante, message.toString());
            }
            valid = true;
            comprovante = file;
        } else {
            // COMO ELE NÃO TA ENTRANDO NESSE ELSE???
            message.append("error: Not found 'Comprovante' for ID");
        }

        return new RespostaComprovante(valid, comprovante , message.toString());
    }


}

package com.porto.paineldecontas.web.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "statusconta")
public class StatusConta {
    public enum NomesStatus {
        INDISPONIVEL,
        A_PAGAR,
        PAGA
    }

    @Id
    @Column(name = "contames_id")
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "contames_id")
    private ContaMes contaMes;

    private String status;

    public void setId(Long id) {this.id = id;}
    public void setStatus(String status) {this.status = status;}
    public void setStatus(NomesStatus status) {this.status = statusNameToString(status);}
    public void setContaMes(ContaMes contaMes) { this.contaMes = contaMes; }
    public ContaMes getContaMes() { return contaMes; }
    public Long getId() {return id;}
    public String getStatus() {return status;}

    public StatusConta() {};
    
    public StatusConta(ContaMes contaMes, String status) {
        this.contaMes = contaMes;
        this.status = status;
    }

    public StatusConta(ContaMes contaMes, NomesStatus status) {
        this.contaMes = contaMes;
        this.status = statusNameToString(status);
    }

    public static String statusNameToString(NomesStatus ns){
        switch (ns) {
            case INDISPONIVEL: return "Indisponível";
            case A_PAGAR: return "À Pagar";
            case PAGA: return "Paga";
        }
        return "";
    }


}

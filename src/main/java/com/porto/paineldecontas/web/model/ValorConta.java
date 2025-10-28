package com.porto.paineldecontas.web.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "valorconta")
public class ValorConta {
    @Id
    @Column(name = "contames_id")
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "contames_id")
    private ContaMes contaMes;

    private Float valor;

    public ValorConta() {
    // Required by JPA
    }

    public void setId(Long id) {this.id = id;}
    public void setValor(Float valor) {this.valor = valor;}
    public void setContaMes(ContaMes contaMes) { this.contaMes = contaMes; }
    public ContaMes getContaMes() { return contaMes; }
    public Long getId() {return id;}
    public Float getValor() {return valor;}



}

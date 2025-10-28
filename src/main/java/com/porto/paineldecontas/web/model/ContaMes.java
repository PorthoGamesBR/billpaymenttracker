package com.porto.paineldecontas.web.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "contasmes", uniqueConstraints = {@UniqueConstraint(columnNames = {"name","month","year"})})
public class ContaMes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false, nullable = false)
    private Long id;
    private String name;
    private Integer month;
    private Integer year;

    @OneToOne(optional = true, mappedBy = "contaMes", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private ValorConta valor;

    @OneToOne(mappedBy = "contaMes", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private StatusConta status;

    @OneToOne(optional = true, mappedBy = "contaMes", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private Comprovante comprovante;

    public ContaMes() {
    // Required by JPA
    }

    public ContaMes(String name, Integer month, Integer year, ValorConta valor, StatusConta status, Comprovante comprovante) {
        this.name = name;
        this.month = month;
        this.year = year;
        this.valor = valor;
        this.status = status;
        this.comprovante = comprovante;
        if (this.valor != null) this.valor.setContaMes(this);
        if (this.status != null) this.status.setContaMes(this);
        if (this.comprovante != null) this.comprovante.setContaMes(this);
    }

    public ValorConta getValor() {
        return valor;
    }
    public void setValor(ValorConta valor) {
        if (this.valor != null) this.valor.setContaMes(null);
        this.valor = valor;
        if (this.valor != null) this.valor.setContaMes(this);
    }

    public StatusConta getStatus() {
        return status;
    }
    public void setStatus(StatusConta status) {
        if (this.status != null) this.status.setContaMes(null);
        this.status = status;
        if (this.status != null) this.status.setContaMes(this);
    }

    public Comprovante getComprovante() {
        return comprovante;
    }
    public void setComprovante(Comprovante comprovante) {
        if (this.comprovante != null) this.comprovante.setContaMes(null);
        this.comprovante = comprovante;
        if (this.comprovante != null) this.comprovante.setContaMes(this);
    }
    public void setId(Long id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setMonth(Integer month) {this.month = month;}
    public void setYear(Integer year) {this.year = year;}

    public Long getId() {return id;}
    public String getName() {return name;}
    public Integer getMonth() {return month;}
    public Integer getYear() {return year;}



}

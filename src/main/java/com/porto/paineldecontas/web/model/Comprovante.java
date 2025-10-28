package com.porto.paineldecontas.web.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "comprovante")
public class Comprovante {
    @Id
    @Column(name = "contames_id")
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "contames_id")
    private ContaMes contaMes;

    private String path;

    public Comprovante() {}

    public Comprovante(ContaMes contaMes, String path) {
        this.contaMes = contaMes;
        this.path = path;
    }

    public void setId(Long id) {this.id = id;}
    public void setPath(String path) {this.path = path;}
    public void setContaMes(ContaMes contaMes) { this.contaMes = contaMes; }
    public ContaMes getContaMes() { return contaMes; }
    public Long getId() {return id;}
    public String getPath() {return path;}



}

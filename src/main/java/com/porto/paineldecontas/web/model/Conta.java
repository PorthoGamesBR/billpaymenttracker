package com.porto.paineldecontas.web.model;

import java.sql.Date;

import org.springframework.format.annotation.DateTimeFormat;

public class Conta {
    private Long id;
    private String name;
    @DateTimeFormat(pattern = "dd/MM")
    private Date dueDate;
    private String status;

    public Conta(Long id, String name, Date dueDate, String status){
        setId(id);
        setName(name);
        setDueDate(dueDate);
        setStatus(status);
    }

    public void setId(Long id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setDueDate(Date date) {this.dueDate = date;}
    public void setStatus(String status) {this.status = status;}

    public Long getId() {return id;}
    public String getName() {return name;}
    public Date getDueDate() {return dueDate;}
    public String getStatus() {return status;}

}

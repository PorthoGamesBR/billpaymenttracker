package com.porto.paineldecontas.web.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "dueday", uniqueConstraints = {@UniqueConstraint(columnNames = {"name","day"})})
public class DueDay {
    @Id
    @Column(name = "name", updatable = false, nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer day;

    public DueDay() {
    // Required by JPA
    }

    public DueDay(String name, Integer day) {
        this.name = name;
        this.day = day;
    }

    public void setName(String name) {this.name = name;}
    public void setDay(Integer day) {this.day = day;}

    public String getName() {return name;}
    public Integer getDay() {return day;}

}

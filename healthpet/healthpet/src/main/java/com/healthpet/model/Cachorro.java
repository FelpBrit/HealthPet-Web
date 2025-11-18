package com.healthpet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "cachorro")
public class Cachorro extends Animal {

    private String porte; // pequeno / médio / grande

    public Cachorro() {}

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }
}

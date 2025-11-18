package com.healthpet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "gato")
public class Gato extends Animal {

    private String pelagem;      // curta, longa, mista
    private String temperamento; // dócil, agressivo, tímido etc.

    public Gato() {}

    public String getPelagem() {
        return pelagem;
    }

    public void setPelagem(String pelagem) {
        this.pelagem = pelagem;
    }

    public String getTemperamento() {
        return temperamento;
    }

    public void setTemperamento(String temperamento) {
        this.temperamento = temperamento;
    }
}

package com.dest1.GTA_VI.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class GTAVI {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    private String personagens;
    private String missao;
    private String veiculo;
    private String arma;

    public GTAVI(){}

    public GTAVI(String personagens, String missao, String veiculo, String arma) {
        this.personagens = personagens;
        this.missao = missao;
        this.veiculo = veiculo;
        this.arma = arma;
    }

    public GTAVI(int id, String personagens, String missao, String veiculo, String arma) {
        this.id = id;
        this.personagens = personagens;
        this.missao = missao;
        this.veiculo = veiculo;
        this.arma = arma;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPersonagens() {
        return personagens;
    }

    public void setPersonagens(String personagens) {
        this.personagens = personagens;
    }

    public String getMissao() {
        return missao;
    }

    public void setMissao(String missao) {
        this.missao = missao;
    }

    public String getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(String veiculo) {
        this.veiculo = veiculo;
    }

    public String getArma() {
        return arma;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }
}
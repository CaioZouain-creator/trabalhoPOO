/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sip;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author Caio Zouain
 */
public class Animal {

    private int id;
    private String nome;
    private String especie;
    private String raca;
    private String dataNascimento;
    private double peso;
    private Tutor tutor;
    private HistoricoClinico historico;

    public Animal() {
    }

    public Animal(int id, String nome, String especie, String raca, String dataNascimento, double peso, Tutor tutor, HistoricoClinico historico) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.dataNascimento = dataNascimento;
        this.peso = peso;
        this.tutor = tutor;
        this.historico =  new HistoricoClinico(id);
    }

    

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public HistoricoClinico getHistorico() {
        return historico;
    }

    public void setDataNascimento(String dataNascimento) {
        if (dataNascimento != null && !dataNascimento.isEmpty()) {
            this.dataNascimento = dataNascimento;
        }
    }

    public void setPeso(double peso) {
        if (peso > 0) {
            this.peso = peso;
        }
    }

    public double getPeso() {
        return peso;
    }

    public int calcularIdade() {
        try {
            LocalDate nascimento = LocalDate.parse(dataNascimento);
            return Period.between(nascimento, LocalDate.now()).getYears();
        } catch (Exception e) {
            return 0;
        }
    }

    public void exibir() {
        String nomeTutor = "Sem tutor";
        if (tutor != null) {
            nomeTutor = tutor.getNome();
        }
        System.out.println("Animal: " + nome + " Raça:" + raca + " Tutor: " + nomeTutor);
    }
}



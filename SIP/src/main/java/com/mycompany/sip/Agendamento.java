/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sip;

import java.util.ArrayList;

/**
 *
 * @author Caio Zouain
 */
public class Agendamento {

    private int id;
    private String dataHora, tipo, status, sala;
    private Animal animal;
    private Veterinario veterinario;
    private Notificador notificador;
    private ArrayList<String> historico;

    public Agendamento() {
    }

    public Agendamento(int id, String dataHora, String tipo, String status, Animal animal, Veterinario veterinario, String sala, Notificador notificador, ArrayList<String> historico) {
        this.id = id;
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.status = status;
        this.animal = animal;
        this.veterinario = veterinario;
        this.sala = sala;
        this.notificador = notificador;
        this.historico = new ArrayList<String>();
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sip;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Caio Zouain
 */
public class Veterinario extends Usuario {
    private String crmv, especialidade, texto;
    private boolean disponivel;

    public Veterinario() {
    }

    public Veterinario(String cmrv, String especialidade, int id, String nome, String email, String senha, String perfil) {
        super(id, nome, email, senha, perfil);
        this.crmv = crmv;
        this.especialidade = especialidade;
    }

    public String getCmrv() {
        return crmv;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    
    public void registrarLaudo(int id, String texto) {
 System.out.println("Laudo registrado no prontuario " + id + " Descricao do laudo: " + texto);
 }
    
    public void emitirPrescricao(int id, String texto) {
 System.out.println("Prescricao emitida no atendimento: " + id + "Prescrição: " + texto);
 }
 public List<String> consultarAgenda() {
 return new ArrayList<String>();
 }
 @Override
 public void exibir() {
 System.out.println("veterinario: " + getNome() + " CRMV: " + crmv + " Especialidade: " + especialidade);
 }

 
    
    
}

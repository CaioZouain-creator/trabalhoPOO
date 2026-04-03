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
public class Adiministrador extends Usuario {

    private int nivelacesso;
    private String departamento, tipo;

    public Adiministrador() {
    }

    public Adiministrador(int id, String nome, String email, String senha, String perfil) {
        super(id, nome, email, senha, perfil);
    }

    public boolean excluirRegistro(int id, String tipo) {
        System.out.println("Administrador excluiu registro " + id + " do tipo: " + tipo);
        return true;
    }

    public void ajustarEstoque(ItemEstoque item, int qtd) {
        if (item != null) {
            if (qtd > 0) {
                item.darEntrada(qtd, getNome());
            } else if (qtd < 0) {
                item.darSaida(qtd, getNome());
            }
        }
    }

    public void gerenciarUsuario(Usuario u) {
        if (u != null) {
            System.out.println("Gerenciando usuario: " + u.getNome());
        }
    }

    public List<String> visualizarLogs() {
        return new ArrayList<String>();
    }
    
    @Override
 public void exibir() {
 System.out.println("Administrador:  " + getNome() + " Departamento: " + departamento + " Nivel de acesso: " + nivelacesso);
 }


}

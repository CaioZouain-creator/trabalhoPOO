/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sip;

/**
 *
 * @author Caio Zouain
 */
public class Usuario {
    protected int id;
    protected String nome, email, senha, perfil;
    protected boolean ativo;

    public Usuario() {
    }

    public Usuario(int id, String nome, String email, String senha, String perfil) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getPerfil() {
        return perfil;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setNome(String nome) {
        if(nome != null){
                this.nome = nome;}
    }

    public void setEmail(String email) {
         if (email.contains("@")){
        this.email = email;}
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    public boolean login(String email, String senha){
        return this.email.equals(email) && this.senha.equals(senha);
    }
    
    public void logout(){
        System.out.println("Voce fez o logout");
    }

    public void desativar(){
        this.ativo = false;
    }
    
    public void exibir(){
        System.out.println("Usuario: " + getNome() + " Perfil: " + getPerfil() );
    }
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sip;

/**
 *
 * @author Caio Zouain
 */
public class ItemEstoque {

    private String nome, lote, validade, responsavelRetirada, categoria;
    private int id, quantidade, quantidadeMinima;
    private boolean controlado;

    public ItemEstoque() {
    }

    public ItemEstoque(String nome, String lote, int id, int quantidade, int quantidadeMinima) {
        this.nome = nome;
        this.lote = lote;
        this.id = id;
        this.quantidade = quantidade;
        this.quantidadeMinima = quantidadeMinima;
    }

    public void darEntrada(int qtd, String resp) {
        if (qtd <= 0) {
            System.out.println("Entrada invalida");
        } else {
            this.quantidade += qtd;
            this.responsavelRetirada = resp;
        }
    }

    public boolean darSaida(int qtd, String resp) {
        if (qtd <= 0 || qtd > quantidade) {
            return false;
        }
        this.quantidade -= qtd;
        this.responsavelRetirada = resp;
        return true;
    }

    public boolean reservar(int qtd) {
        if (qtd <= quantidade) {
            quantidade -= qtd;
            return true;
        } else {
            return false;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean isAbaixoMinimo() {
        return quantidade < quantidadeMinima;
    }

    public boolean isControlado() {
        return controlado;
    }

    public boolean isVencido() {
        return java.time.LocalDate.parse(validade).isBefore(java.time.LocalDate.now());
    }

    public String getLote() {
        return lote;
    }

    public void exibir() {
        System.out.println(nome + " Qtd: " + quantidade + " Minimo: " + quantidadeMinima + " Validade: " + validade);
    }

}

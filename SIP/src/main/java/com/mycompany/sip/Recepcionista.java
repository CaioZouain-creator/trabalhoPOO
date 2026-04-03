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
public class Recepcionista extends Usuario {

    private String ramal, turno;
    private static ArrayList<Tutor> tutores = new ArrayList<Tutor>();
    private static ArrayList<Animal> animais = new ArrayList<Animal>();
    private static ArrayList<Agendamento> agendamentos = new ArrayList<Agendamento>();
    private static ArrayList<RegistroClinico> registros = new ArrayList<RegistroClinico>();

    public Recepcionista() {
    }

    public Recepcionista(String ramal, String turno, int id, String nome, String email, String senha, String perfil) {
        super(id, nome, email, senha, perfil);
        this.ramal = ramal;
        this.turno = turno;
    }

    public void cadastrarTutor(Tutor t) {
        if (t == null) {
            return;
        }
        Tutor existente = buscarTutor(t.getCpf());
        if (existente == null) {
            tutores.add(t);
        }
    }

    public void cadastrarAnimal(Animal a) {
        if (a == null) {
            return;
        }
        Animal existente = buscarAnimal(String.valueOf(a.getId()));
        if (existente == null) {
            animais.add(a);
            Tutor tutor = a.getTutor();
            if (tutor != null) {
                tutor.adicionarAnimal(a);
                cadastrarTutor(tutor);
            }
        }
    }

    public boolean agendarConsulta(Agendamento ag) {
        if (ag == null) {
            return false;
        }
        boolean ok = ag.agendar();
        if (ok) {
            agendamentos.add(ag);
        }
        return ok;
    }

    public void cancelarConsulta(int id) {
        for (int i = 0; i < agendamentos.size(); i++) {
            if (agendamentos.get(i).getId() == id) {
                agendamentos.get(i).cancelar("Cancelado pela recepcao");
                return;
            }
        }
    }

    public Tutor buscarTutor(String termo) {
        if (termo == null) {
            return null;
        }
        for (int i = 0; i < tutores.size(); i++) {
            Tutor t = tutores.get(i);
            if (t.getNome().equalsIgnoreCase(termo) || t.getCpf().equalsIgnoreCase(termo) || t.getTelefone().equalsIgnoreCase(termo) || String.valueOf(t.getId()).equals(termo)) {
                return t;
            }
        }
        return null;
    }

    public Animal buscarAnimal(String termo) {
        if (termo == null) {
            return null;
        }
        for (int i = 0; i < animais.size(); i++) {
            Animal a = animais.get(i);
            if (a.getNome().equalsIgnoreCase(termo)
                    || String.valueOf(a.getId()).equals(termo)) {
                return a;
            }
        }
        return null;
    }

    public static void registrarRegistro(RegistroClinico r) {
        if (r != null) {
            registros.add(r);
        }
    }

    public static RegistroClinico buscarRegistroPorId(int id) {
        for (int i = 0; i < registros.size(); i++) {
            if (registros.get(i).getId() == id) {
                return registros.get(i);
            }
        }
        return null;
    }

    public static ArrayList<Agendamento> getAgendamentos() {
        return agendamentos;
    }

    public static ArrayList<Tutor> getTutores() {
        return tutores;
    }

    public static ArrayList<Animal> getAnimais() {
        return animais;
    }

    public static boolean removerAgendamentoPorId(int id) {
        for (int i = 0; i < agendamentos.size(); i++) {
            if (agendamentos.get(i).getId() == id) {
                agendamentos.remove(i);
                return true;
            }
        }
        return false;
    }

    public static boolean removerTutorPorId(int id) {
        for (int i = 0; i < tutores.size(); i++) {
            if (tutores.get(i).getId() == id) {
                tutores.remove(i);
                return true;
            }
        }
        return false;
    }

    public static boolean removerAnimalPorId(int id) {
        for (int i = 0; i < animais.size(); i++) {
            if (animais.get(i).getId() == id) {
                animais.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public void exibir() {
        System.out.println("Recepcionista: " + getNome() + " Ramal: " + ramal + " Turno: " + turno);
    }
}



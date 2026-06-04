package main;

import model.Perfil;
import model.Projeto;
import model.StatusProjeto;
import model.Usuario;

public class Main {

    public static void main(String[] args) {

        Usuario gerente = new Usuario(
                "Wagner Teodoro",
                "000.000.000-00",
                "wagner_teo@hotmail.com",
                "Gerente de Projetos",
                "wagner",
                "123456",
                Perfil.GERENTE
        );

        Projeto projeto = new Projeto(
                "Sistema de Gestão de Projetos e Equipes",
                "Sistema para controle de projetos, equipes e tarefas.",
                "01/06/2026",
                "30/06/2026",
                StatusProjeto.EM_ANDAMENTO,
                gerente
        );

        System.out.println("===== SISTEMA DE GESTÃO DE PROJETOS E EQUIPES =====");
        System.out.println("Projeto: " + projeto.getNome());
        System.out.println("Status: " + projeto.getStatus());
        System.out.println("Gerente: " + projeto.getGerenteResponsavel().getNomeCompleto());
    }
}
package com.escalonador.simulador_escalonamento.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Processo {

    private String id;
    private int tempoChegada;
    private int duracao;
    private int prioridade;

    private int inicioExecucao;
    private int terminoExecucao;
    private int tempoEspera;
    private int tempoTurnaround;

    private int restante;
}
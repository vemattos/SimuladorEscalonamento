package com.escalonador.simulador_escalonamento.service;

import com.escalonador.simulador_escalonamento.model.Processo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Component
public class FCFS {

    public List<Processo> executar(List<Processo> entrada) {

        List<Processo> processos = new ArrayList<>(entrada);
        processos.sort(Comparator.comparingInt(Processo::getTempoChegada));

        int tempoAtual = 0;

        for (Processo p : processos) {

            if (tempoAtual < p.getTempoChegada()) {
                tempoAtual = p.getTempoChegada();
            }

            p.setInicioExecucao(tempoAtual);
            tempoAtual += p.getDuracao();
            p.setTerminoExecucao(tempoAtual);

            p.setTempoEspera(p.getInicioExecucao() - p.getTempoChegada());
            p.setTempoTurnaround(p.getTerminoExecucao() - p.getTempoChegada());
        }

        return processos;
    }
}

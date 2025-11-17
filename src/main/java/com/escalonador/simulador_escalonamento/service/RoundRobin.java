package com.escalonador.simulador_escalonamento.service;

import com.escalonador.simulador_escalonamento.model.Processo;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class RoundRobin {

    private static final int QUANTUM_PADRAO = 2;

    public List<Processo> executar(List<Processo> entrada, int quantum) {

        if (quantum <= 0) quantum = QUANTUM_PADRAO;

        List<Processo> processos = new ArrayList<>();
        for (Processo p : entrada) {
            p.setRestante(p.getDuracao());
            processos.add(p);
        }

        processos.sort(Comparator.comparingInt(Processo::getTempoChegada));

        Queue<Processo> fila = new LinkedList<>();
        List<Processo> resultado = new ArrayList<>();

        int tempoAtual = processos.get(0).getTempoChegada();
        int index = 0;

        while (resultado.size() < processos.size()) {

            while (index < processos.size() && processos.get(index).getTempoChegada() <= tempoAtual) {
                fila.offer(processos.get(index));
                index++;
            }

            if (fila.isEmpty()) {
                tempoAtual++;
                continue;
            }

            Processo p = fila.poll();

            if (p.getInicioExecucao() == 0 && p.getTempoChegada() < tempoAtual) {
                p.setInicioExecucao(tempoAtual);
            }

            int exec = Math.min(p.getRestante(), quantum);

            p.setRestante(p.getRestante() - exec);
            tempoAtual += exec;

            while (index < processos.size() && processos.get(index).getTempoChegada() <= tempoAtual) {
                fila.offer(processos.get(index));
                index++;
            }

            if (p.getRestante() > 0) {
                fila.offer(p);
            } else {
                p.setTerminoExecucao(tempoAtual);
                p.setTempoEspera(p.getTerminoExecucao() - p.getTempoChegada() - p.getDuracao());
                p.setTempoTurnaround(p.getTerminoExecucao() - p.getTempoChegada());
                resultado.add(p);
            }
        }

        return resultado;
    }
}

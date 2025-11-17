package com.escalonador.simulador_escalonamento.service;

import com.escalonador.simulador_escalonamento.model.Processo;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class SRTF {

    public List<Processo> executar(List<Processo> entrada) {

        List<Processo> processos = new ArrayList<>();
        for (Processo p : entrada) {
            p.setRestante(p.getDuracao());
            processos.add(p);
        }

        processos.sort(Comparator.comparingInt(Processo::getTempoChegada));

        int tempoAtual = 0;
        int finalizados = 0;

        Processo atual = null;

        while (finalizados < processos.size()) {

            Processo menorRestante = null;

            for (Processo p : processos) {
                if (p.getTempoChegada() <= tempoAtual && p.getRestante() > 0) {
                    if (menorRestante == null || p.getRestante() < menorRestante.getRestante()) {
                        menorRestante = p;
                    }
                }
            }

            atual = menorRestante;

            if (atual == null) {
                tempoAtual++;
                continue;
            }

            if (atual.getInicioExecucao() == 0 && atual.getTempoChegada() < tempoAtual) {
                atual.setInicioExecucao(tempoAtual);
            }

            atual.setRestante(atual.getRestante() - 1);
            tempoAtual++;

            if (atual.getRestante() == 0) {
                atual.setTerminoExecucao(tempoAtual);

                atual.setTempoEspera(
                        atual.getTerminoExecucao()
                                - atual.getTempoChegada()
                                - atual.getDuracao()
                );

                atual.setTempoTurnaround(
                        atual.getTerminoExecucao()
                                - atual.getTempoChegada()
                );

                finalizados++;
            }
        }

        return processos;
    }
}

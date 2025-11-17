package com.escalonador.simulador_escalonamento.service;

import com.escalonador.simulador_escalonamento.model.Processo;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class PriorityScheduler {

    public List<Processo> executar(List<Processo> entrada) {

        List<Processo> processos = new ArrayList<>(entrada);
        processos.sort(Comparator.comparingInt(Processo::getTempoChegada));

        List<Processo> fila = new ArrayList<>();
        List<Processo> resultado = new ArrayList<>();

        int tempoAtual = 0;
        int index = 0;

        while (resultado.size() < processos.size()) {

            while (index < processos.size() && processos.get(index).getTempoChegada() <= tempoAtual) {
                fila.add(processos.get(index));
                index++;
            }

            if (fila.isEmpty()) {
                tempoAtual = processos.get(index).getTempoChegada();
                continue;
            }

            fila.sort(Comparator.comparingInt(Processo::getPrioridade));
            Processo p = fila.remove(0);

            p.setInicioExecucao(tempoAtual);
            tempoAtual += p.getDuracao();
            p.setTerminoExecucao(tempoAtual);

            p.setTempoEspera(p.getInicioExecucao() - p.getTempoChegada());
            p.setTempoTurnaround(p.getTerminoExecucao() - p.getTempoChegada());

            resultado.add(p);
        }

        return resultado;
    }
}

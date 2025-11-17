package com.escalonador.simulador_escalonamento.service;

import com.escalonador.simulador_escalonamento.model.Processo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EscalonamentoService {

    private final FCFS fcfs;
    private final SJF sjf;
    private final SRTF srtf;
    private final RoundRobin roundRobin;
    private final PriorityScheduler priorityScheduler;

    public List<Processo> executar(String algoritmo, List<Processo> processos, Integer quantum) {

        return switch (algoritmo.toLowerCase()) {
            case "fcfs" -> fcfs.executar(processos);
            case "sjf" -> sjf.executar(processos);
            case "srtf" -> srtf.executar(processos);
            case "rr", "roundrobin" -> roundRobin.executar(processos, quantum != null ? quantum : 2);
            case "prioridade" -> priorityScheduler.executar(processos);
            default -> throw new IllegalArgumentException("Algoritmo desconhecido: " + algoritmo);
        };
    }
}

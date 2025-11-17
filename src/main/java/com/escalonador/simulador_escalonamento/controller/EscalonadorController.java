package com.escalonador.simulador_escalonamento.controller;

import com.escalonador.simulador_escalonamento.model.Processo;
import com.escalonador.simulador_escalonamento.service.EscalonamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/escalonador")
public class EscalonadorController {

    private final EscalonamentoService escalonamentoService;

    public EscalonadorController(EscalonamentoService escalonamentoService) {
        this.escalonamentoService = escalonamentoService;
    }

    @PostMapping("/{algoritmo}")
    public List<Processo> executar(
            @PathVariable String algoritmo,
            @RequestParam(required = false) Integer quantum,
            @RequestBody List<Processo> processos
    ) {
        return escalonamentoService.executar(algoritmo, processos, quantum);
    }
}
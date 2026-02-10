package com.hoppy.financeira.controller;

import com.hoppy.financeira.model.Lancamento;
import com.hoppy.financeira.service.LancamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.hoppy.financeira.dto.LancamentoDTO;

@RestController //dis que essa classe responde requisição http e  retorna json
@RequestMapping("/lancamentos") //Rotas
public class LancamentoController {

    private final LancamentoService service;

    public LancamentoController(LancamentoService service) {
        this.service = service;
    }

    @PostMapping //Endpoint recebe lançamento em json para o service salvar
    public Lancamento criar(@RequestBody Lancamento lancamento) {
        return service.salvar(lancamento); //o requestbody fala para pegar os dados provinientes de json transformar ja em objetos
    }

    //Responsabilidade das entidades
    @PostMapping
    public ResponseEntity<?> criar(@Valid @ResquestBody LancamentoDTO dto) {
        try {
            Lancamento novo = service.converterEDepoisSalvar(dto);
            return new ResponseEntity<>(novo, HttpStatus.CREATED);
        } catch (RegraNegocioException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping //Esse endpoint retorna os lançamentos
    public List<Lancamento> listar() {
        return service.listarTodos();
    }

    @GetMapping("/resumo") //ELe tranforma os dados em informação
    public Map<String, BigDecimal> resumo() {
        Map<String, BigDecimal> resumo = new HashMap<>();
        resumo.put("totalReceitas",service.totalReceitas());
        resumo.put("totalDespesas",service.totalDespesas());
        resumo.put("saldo",service.saldo());
        return resumo;
    }
}

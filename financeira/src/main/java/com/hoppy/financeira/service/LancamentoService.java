package com.hoppy.financeira.service;


import com.hoppy.financeira.model.Lancamento;
import com.hoppy.financeira.model.TipoLancamento;
import com.hoppy.financeira.repository.LancamentoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LancamentoService {

    private final LancamentoRepository repository;

    public LancamentoService(LancamentoRepository repository) {
        this.repository = repository;
    }

    public Lancamento salvar(Lancamento lancamento) {
        return repository.save(lancamento);
    }

    public List<Lancamento> listarTodos() {
        return repository.findAll();
    }

    public BigDecimal totalReceitas() {
        return repository.findAll().stream()//Vai filtrar
                .filter(l -> l.getTipo() == TipoLancamento.RECEITA)//chama o metodo, verifica o atual para ver seu tipo
                .map(Lancamento::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public BigDecimal totalDespesas() {
        return repository.findAll().stream()
                .filter(l -> l.getTipo() == TipoLancamento.DESPESA)
                .map(Lancamento::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal saldo() {
        return totalReceitas().subtract(totalDespesas());
    }
}

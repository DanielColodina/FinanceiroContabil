package com.hoppy.financeira.repository;

import com.hoppy.financeira.model.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LancamentoRepository extends JpaRepository <Lancamento, Long>{
    //Noa faz nada apenas o spring cria
}

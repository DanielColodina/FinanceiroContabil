package com.hoppy.financeira.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity //Chamo o entity ele fala com o spring para criar uma tabela no banco
public class Lancamento {


    @Id //Geraçao de valor automatica com a chave primeria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //guarda o valor da generaçao do tupo na variavel
    private Long id; //Especifica a variavel
    //long sao para 64 bites, supera valores de bilhoes

    @Enumerated(EnumType.STRING)
    private TipoLancamento tipo;

    private BigDecimal valor; //BigDecimal eviota os erros de arredondamento
    private String categoria;
    private LocalDate data; //Cria apenas a data e nao precisa de hora
    private String descricao;

    //geterrs e seterres
    //São para o Spring leia e grave os dados

    public String getCategoria() {
        return categoria;
    }
    //Ele lê um valor alterar dados
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    //Modifica os valores permitindo validações de alterrear
    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoLancamento getTipo() {
        return tipo;
    }

    public void setTipo(TipoLancamento tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
}

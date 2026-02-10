package com.hoppy.financeira.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class LancamentoDTO {

    @NotNull(message  = "Esse campo é obrigatorio!")
    private String tipo;

    @NotNull(message = "Esse valor é obrigatorio!")
    @Positive(message = "So aceita valores positivos! ")
    private BigDecimal valor;

    @NotNull(message = "Esse campo é obrigatorio!")
    private String categoria;

    private LocalDate data;
    private String descricao;

    public @NotNull(message = "Esse campo é obrigatorio!") String getCategoria() {
        return categoria;
    }

    public void setCategoria(@NotNull(message = "Esse campo é obrigatorio!") String categoria) {
        this.categoria = categoria;
    }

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

    public @NotNull(message = "Esse campo é obrigatorio!") String getTipo() {
        return tipo;
    }

    public void setTipo(@NotNull(message = "Esse campo é obrigatorio!") String tipo) {
        this.tipo = tipo;
    }

    public @NotNull(message = "Esse valor é obrigatorio!") @Positive(message = "So aceita valores positivos! ") BigDecimal getValor() {
        return valor;
    }

    public void setValor(@NotNull(message = "Esse valor é obrigatorio!") @Positive(message = "So aceita valores positivos! ") BigDecimal valor) {
        this.valor = valor;
    }
}

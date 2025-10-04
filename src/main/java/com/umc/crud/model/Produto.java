package com.umc.crud.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Produto {

    private int id;
    private String codigoBarras;
    private int ordemLista;
    private String ncm;
    private BigDecimal peso;
    private String descricao;
    private String unidade;
    private String tipo;
    private BigDecimal precoCusto;
    private BigDecimal precoVenda;
    private BigDecimal valorMinimo;
    private BigDecimal valorMaximo;
    private boolean controlarEstoque;
    private int estoqueMinimo;
    private int estoqueAtual;

    public BigDecimal calcularLucro() {
        if (precoCusto == null || precoVenda == null || precoCusto.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal lucro = ((precoVenda.subtract(precoCusto)).divide(precoCusto, 4, RoundingMode.HALF_UP));
        return lucro.multiply(new BigDecimal("100")).setScale(2, RoundingMode.HALF_UP);
    }

    public boolean verificarEstoque() {
        return this.estoqueAtual > this.estoqueMinimo;
    }

    public void atualizarEstoque(int quantidade) {
        this.estoqueAtual += quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public int getOrdemLista() {
        return ordemLista;
    }

    public void setOrdemLista(int ordemLista) {
        this.ordemLista = ordemLista;
    }

    public String getNcm() {
        return ncm;
    }

    public void setNcm(String ncm) {
        this.ncm = ncm;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(BigDecimal precoCusto) {
        this.precoCusto = precoCusto;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    public BigDecimal getValorMinimo() {
        return valorMinimo;
    }

    public void setValorMinimo(BigDecimal valorMinimo) {
        this.valorMinimo = valorMinimo;
    }

    public BigDecimal getValorMaximo() {
        return valorMaximo;
    }

    public void setValorMaximo(BigDecimal valorMaximo) {
        this.valorMaximo = valorMaximo;
    }

    public boolean isControlarEstoque() {
        return controlarEstoque;
    }

    public void setControlarEstoque(boolean controlarEstoque) {
        this.controlarEstoque = controlarEstoque;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(int estoqueMinimo) {
        this.estoqueMinimo = estoqueMinimo;
    }

    public int getEstoqueAtual() {
        return estoqueAtual;
    }

    public void setEstoqueAtual(int estoqueAtual) {
        this.estoqueAtual = estoqueAtual;
    }
    
    
}
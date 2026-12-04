package br.com.lukas.pisos_api.orcamento;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Orcamento {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;
    private String nomeCliente;
    private String numeroCelular;
    private String endereco;
    private Float metragem;
    private BigDecimal valor;
    private LocalDate dataCriacao;
    private LocalDate dataVisita;
    private LocalDate dataInicio;
    private LocalDate dataFinalizacao;

    public String getRaspador() {
        return raspador;
    }

    public void setRaspador(String raspador) {
        this.raspador = raspador;
    }

    private String raspador;

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDate getDataVisita() {
        return dataVisita;
    }

    public void setDataVisita(LocalDate dataVisita) {
        this.dataVisita = dataVisita;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFinalizacao() {
        return dataFinalizacao;
    }

    public void setDataFinalizacao(LocalDate dataFinalizacao) {
        this.dataFinalizacao = dataFinalizacao;
    }

    public enum Servico {
        RASPAGEM,
        APLICACAO,
        COLOCACAO
    }
    @Enumerated(EnumType.STRING)
    private Servico tipoServico;

    public enum StatusOrcamento{
         PENDENTE, //Visita Pendente
         AGENDADO, //Visita Agendada
         INICIADO, //Obra Iniciada
         CONCLUIDO, //Obra Concluida
         CANCELADO  //Cancelado
    }
    @Enumerated(EnumType.STRING)
    private StatusOrcamento statusOrcamento;

    public enum Produto {
        BONA,
        SINTEKO,
        CASCOLAC,
        NENHUM                                  //TODO: perguntar as opcoes de resina
    }
    @Enumerated(EnumType.STRING)
    private Produto tipoProduto;

    public Produto getTipoProduto() {
        return tipoProduto;
    }

    public void setTipoProduto(Produto tipoProduto) {
        this.tipoProduto = tipoProduto;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getNumeroCelular() {
        return numeroCelular;
    }

    public void setNumeroCelular(String numeroCelular) {
        this.numeroCelular = numeroCelular;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Float getMetragem() {
        return metragem;
    }

    public void setMetragem(Float metragem) {
        this.metragem = metragem;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Servico getTipoServico() {
        return tipoServico;
    }

    public void setTipoServico(Servico tipoServico) {
        this.tipoServico = tipoServico;
    }

    public StatusOrcamento getStatusOrcamento() {
        return statusOrcamento;
    }

    public void setStatusOrcamento(StatusOrcamento statusOrcamento) {
        this.statusOrcamento = statusOrcamento;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

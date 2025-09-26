package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Projeto {
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataPrevistaEntrega;
    private String status;
    private Usuario gerente;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Projeto(String descricao, LocalDate dataInicio, LocalDate dataPrevistaEntrega, String status, Usuario gerente) {
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataPrevistaEntrega = dataPrevistaEntrega;
        this.status = status;
        this.gerente = gerente;
    }

    // Getters e Setters
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataPrevistaEntrega() {
        return dataPrevistaEntrega;
    }

    public void setDataPrevistaEntrega(LocalDate dataPrevistaEntrega) {
        this.dataPrevistaEntrega = dataPrevistaEntrega;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Usuario getGerente() {
        return gerente;
    }

    public void setGerente(Usuario gerente) {
        this.gerente = gerente;
    }

    @Override
    public String toString() {
        return "📌 Projeto: " + descricao +
               "\n   Data Início: " + (dataInicio != null ? dataInicio.format(formatter) : "N/A") +
               "\n   Data Prevista: " + (dataPrevistaEntrega != null ? dataPrevistaEntrega.format(formatter) : "N/A") +
               "\n   Status: " + status +
               "\n   Gerente: " + (gerente != null ? gerente.getNomeCompleto() : "N/A");
    }
}

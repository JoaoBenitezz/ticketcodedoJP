package br.com.ticketcode.model;

import java.util.ArrayList;
import java.util.List;

public class Ticket {

    private final int numeroTicket;
    private final String titulo;
    private final String descricao;
    private final String emailSolicitante;
    private final String departamento;
    private final String versaoSistema;
    private final List<String> anexos;
    private final boolean urgente;

    private Ticket(Builder builder) {
        this.numeroTicket = builder.numeroTicket;
        this.titulo = builder.titulo;
        this.descricao = builder.descricao;
        this.emailSolicitante = builder.emailSolicitante;
        this.departamento = builder.departamento;
        this.versaoSistema = builder.versaoSistema;
        this.anexos = List.copyOf(builder.anexos);
        this.urgente = builder.urgente;
    }

    public int getNumeroTicket() {
        return numeroTicket;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getEmailSolicitante() {
        return emailSolicitante;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getVersaoSistema() {
        return versaoSistema;
    }

    public List<String> getAnexos() {
        return anexos;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public boolean possuiAnexos() {
        return !anexos.isEmpty();
    }

    public static class Builder {
        private int numeroTicket;
        private String titulo;
        private String descricao;
        private String emailSolicitante;
        private String departamento = "Atendimento Geral";
        private String versaoSistema = "Sem versão informada";
        private List<String> anexos = new ArrayList<>();
        private boolean urgente;

        public Builder numeroTicket(int numeroTicket) {
            this.numeroTicket = numeroTicket;
            return this;
        }

        public Builder titulo(String titulo) {
            this.titulo = titulo;
            return this;
        }

        public Builder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public Builder emailSolicitante(String emailSolicitante) {
            this.emailSolicitante = emailSolicitante;
            return this;
        }

        public Builder departamento(String departamento) {
            this.departamento = departamento;
            return this;
        }

        public Builder versaoSistema(String versaoSistema) {
            this.versaoSistema = versaoSistema;
            return this;
        }

        public Builder anexos(List<String> anexos) {
            this.anexos = anexos == null ? new ArrayList<>() : new ArrayList<>(anexos);
            return this;
        }

        public Builder urgente(boolean urgente) {
            this.urgente = urgente;
            return this;
        }

        public Ticket build() {
            validarCamposObrigatorios();
            return new Ticket(this);
        }

        private void validarCamposObrigatorios() {
            if (numeroTicket <= 0) {
                throw new IllegalArgumentException("O número do chamado deve ser positivo");
            }
            if (textoVazio(titulo)) {
                throw new IllegalArgumentException("O título do chamado é obrigatório");
            }
            if (textoVazio(descricao)) {
                throw new IllegalArgumentException("A descrição do chamado é obrigatória");
            }
            if (textoVazio(emailSolicitante) || !emailSolicitante.contains("@")) {
                throw new IllegalArgumentException("Informe um e-mail válido para o solicitante");
            }
        }

        private boolean textoVazio(String valor) {
            return valor == null || valor.isBlank();
        }
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "numero=" + numeroTicket +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", solicitante='" + emailSolicitante + '\'' +
                ", departamento='" + departamento + '\'' +
                ", versao='" + versaoSistema + '\'' +
                ", anexos=" + anexos +
                ", urgente=" + urgente +
                '}';
    }
}

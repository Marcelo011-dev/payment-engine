package br.com.pagamentos.domain;

import java.math.BigDecimal;
import java.util.UUID;

public class Pagamento {

    private final UUID id;
    private final String descricao;
    private final BigDecimal valor;
    private StatusPagamento status;

    public Pagamento(String descricao, BigDecimal valor) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição do pagamento é obrigatória.");
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero.");
        }

        this.id = UUID.randomUUID();
        this.descricao = descricao;
        this.valor = valor;
        this.status = StatusPagamento.PENDENTE;
    }

    public void aprovar() {
        if (this.status != StatusPagamento.PENDENTE) {
            throw new IllegalStateException("Só é possível aprovar um pagamento PENDENTE. Status atual: " + this.status);
        }
        this.status = StatusPagamento.APROVADO;
    }

    public void recusar() {
        if (this.status != StatusPagamento.PENDENTE) {
            throw new IllegalStateException("Só é possível recusar um pagamento PENDENTE. Status atual: " + this.status);
        }
        this.status = StatusPagamento.RECUSADO;
    }

    public UUID getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public StatusPagamento getStatus() {
        return status;
    }
}
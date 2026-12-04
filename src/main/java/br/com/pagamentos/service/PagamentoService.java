package br.com.pagamentos.service;

import br.com.pagamentos.domain.Conta;
import br.com.pagamentos.domain.Pagamento;
import br.com.pagamentos.domain.StatusPagamento;

public class PagamentoService {

    public void processarPagamento(Conta conta, Pagamento pagamento) {
        if (conta == null || pagamento == null) {
            throw new IllegalArgumentException("Conta e pagamento são obrigatórios.");
        }

        if (pagamento.getStatus() != StatusPagamento.PENDENTE) {
            throw new IllegalStateException("Apenas pagamentos PENDENTES podem ser processados.");
        }

        conta.sacar(pagamento.getValor());
        pagamento.aprovar();
    }
}


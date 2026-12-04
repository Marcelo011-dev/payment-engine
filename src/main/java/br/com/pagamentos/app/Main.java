package br.com.pagamentos.app;

import br.com.pagamentos.domain.Conta;
import br.com.pagamentos.domain.Pagamento;
import br.com.pagamentos.service.PagamentoService;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Conta conta = new Conta("Marcelo Santos", new BigDecimal("120.00"));
        conta.depositar(new BigDecimal("50.00"));
        System.out.println("Saldo disponível: " + conta.getSaldo());

        Pagamento pagamento = new Pagamento("Pagamento via pix/boleto", new BigDecimal("120.00"));
        PagamentoService pagamentoService = new PagamentoService();

        pagamentoService.processarPagamento(conta, pagamento);

        System.out.println("Status do pagamento: " + pagamento.getStatus());
        System.out.println("Saldo final da conta: " + conta.getSaldo());
    }
}
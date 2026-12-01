package br.com.pagamentos.app;

import br.com.pagamentos.domain.Conta;
import br.com.pagamentos.domain.Pagamento;
import br.com.pagamentos.domain.StatusPagamento;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Pagamento pagamento = new Pagamento("Pagamento via pix/boleto", new  BigDecimal("120.00"));

        System.out.println("ID: " + pagamento.getId());
        System.out.println("Descricao: " + pagamento.getDescricao());
        System.out.println("Valor: " + pagamento.getValor());
        System.out.println("Status inicial: " + pagamento.getStatus());

        pagamento.aprovar();
        System.out.println("Status após aprovar: " + pagamento.getStatus());

        try {
            pagamento.recusar();
        }catch (IllegalStateException e) {
            System.out.println("Bloqueio funcionou e o motivo foi: " + e.getMessage());
        }

        // Integração com Conta
        Conta conta = new Conta("Marcelo Santos", new  BigDecimal("120.00"));
        conta.depositar(new BigDecimal("50.00"));
        System.out.println("Saldo após depósito: " + conta.getSaldo());

        if (pagamento.getStatus() == StatusPagamento.APROVADO) {
            conta.sacar(pagamento.getValor());
            System.out.println("Saldo após pagar o item: " + conta.getSaldo());
        }
    }
}
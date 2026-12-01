# motor de pagamento

Motor de Pagamento e Operações Financeiras desenvolvido em Java com foco em Domain-Driven Design (DDD), encapsulamento e segurança de valores.

## Arquitetura do Projeto

O projeto separa as regras de negócio da camada de execução:

* `br.com.pagamentos.domain`:
  * `Conta`: gere o titular, identificador (`UUID`), saldo com `BigDecimal`, depósitos e saques com validações defensivas.
  * `Pagamento`: representa a transação financeira (`UUID`, descrição, valor em `BigDecimal` e estado) com regras de transição.
  * `StatusPagamento`: enum que controla os estados do pagamento (`PENDENTE`, `APROVADO`, `RECUSADO` etc.) e impede alterações inválidas de estado.
* `br.com.pagamentos.app`:
  * `Main`: classe de execução e teste integrado do fluxo de pagamento, aprovação, bloqueio de transação inválida e movimentação de saldo em conta.

## Como Executar

1. Abre o projeto no **IntelliJ IDEA**.
2. Localiza a classe `Main` em `src/main/java/br/com/pagamentos/app/Main.java`.
3. Executa o método `main` para ver os cenários e validações no console.

## Próximos Passos

* Expandir o ciclo de vida e validações de domínio.
* Evoluir a estrutura para novas camadas e regras financeiras.

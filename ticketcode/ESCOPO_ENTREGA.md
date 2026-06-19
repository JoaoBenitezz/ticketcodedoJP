# Escopo da entrega - Central de Chamados

Este projeto demonstra a aplicação de 6 padrões de projeto em um sistema simples de central de chamados.
A organização de pacotes foi mantida conforme a estrutura original:

- `model`: entidade principal `Ticket`, criada com Builder.
- `factory`: criação das categorias dos chamados com Factory Method.
- `strategy`: cálculo de SLA conforme o nível de urgência.
- `adapter`: adaptação de um serviço externo de e-mail para o padrão esperado pelo sistema.
- `decorator`: inclusão de validação de duplicidade e auditoria sem alterar o serviço base.
- `observer`: publicação de eventos após abertura do chamado, avisando confirmação, fila e métricas.

## O que foi alterado nesta versão

- O contexto visual do exemplo foi ajustado para uma central de chamados corporativa.
- Os exemplos de chamados foram trocados para pagamento, acesso, melhoria e infraestrutura.
- As mensagens exibidas no console foram reescritas.
- As validações do Builder foram centralizadas em um método privado.
- As factories passaram a usar construtor privado e `IllegalArgumentException` para entradas inválidas.
- O Decorator de duplicidade usa o retorno do `Set.add()` para deixar a validação mais direta.
- O Observer ganhou mensagens e resumo de fila diferentes.
- Os prazos de SLA foram ajustados para regras próprias desta versão.

## Como executar

No IntelliJ, abra o projeto e execute a classe:

```text
src/main/java/br/com/ticketcode/Main.java
```

Ou pelo terminal, dentro da pasta do projeto:

```bash
javac -d out/production/ticketcode $(find src/main/java -name "*.java")
java -cp out/production/ticketcode br.com.ticketcode.Main
```

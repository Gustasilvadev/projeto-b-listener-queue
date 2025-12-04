
```markdown
# 🛠️ ProjetoB-Processor: Microserviço Processador RabbitMQ (Porta 8500)

Este é o microserviço consumidor/ouvinte (`Processor`) da arquitetura de comunicação assíncrona Request/Reply. Ele executa a regra de negócio central: transformar uma string de entrada para o formato MAIÚSCULO.

## ⚙️ Funcionalidade

1.  Escuta a fila `provac2GustavoMartins` usando o `@RabbitListener`.
2.  Quando uma mensagem chega, o método `subscribe` é acionado.
3.  O texto é transformado para maiúsculas (`toUpperCase()`).
4.  O valor retornado pelo método é automaticamente enviado de volta ao Projeto A como resposta (mecanismo Request/Reply do Spring AMQP).


## 🔗 Relação com Projeto A

Este serviço funciona como o backend para o `ProjetoA-Sender`. Ele deve ser iniciado **antes** do Projeto A para garantir que o Listener esteja ativo e a fila esteja configurada para receber requisições de processamento.
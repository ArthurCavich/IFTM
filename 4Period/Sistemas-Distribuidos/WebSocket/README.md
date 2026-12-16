# Chat WebSocket com Spring Boot

Projeto didático baseado nos slides de Sistemas Distribuídos. O servidor usa Spring WebSocket com STOMP, e o cliente fica em `src/main/resources/static/index.html`.

## Executar

Com Java 17 instalado, na pasta deste projeto:

```powershell
.\mvnw.cmd spring-boot:run
```

Abra [http://localhost:8080](http://localhost:8080) em duas abas para testar a conversa. Cada pessoa informa um nome, conecta e envia mensagens públicas.

## Destinos STOMP

- O cliente conecta em `/ws`.
- O cliente envia para `/app/chat.join`, `/app/chat.leave` e `/app/chat.send`.
- O servidor publica as respostas em `/topic/public`; todos os clientes inscritos nesse tópico as recebem.

O exemplo mantém os dados somente em memória e não autentica usuários. A configuração de origem aceita qualquer domínio para facilitar a demonstração; em produção, limite as origens permitidas e adicione autenticação.

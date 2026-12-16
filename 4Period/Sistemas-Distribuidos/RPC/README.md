# Exemplos de RPC

Este diretório contém os exemplos práticos 2 e 3 dos slides:

- [`protobuf-basico`](./protobuf-basico): serialização manual de uma mensagem Protobuf e comparação do tamanho com JSON.
- [`grpc-servidor`](./grpc-servidor): serviço gRPC na porta `50051`.
- [`grpc-cliente`](./grpc-cliente): cliente gRPC que consulta o servidor.

## Pré-requisitos

- JDK 17 ou superior
- Maven 3.8 ou superior

O exemplo Protobuf também precisa do compilador `protoc` compatível com a versão Java `3.25.5`. Os comandos e passos para cada exemplo estão nos respectivos READMEs.

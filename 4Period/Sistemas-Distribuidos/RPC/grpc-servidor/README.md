# gRPC - aplicação servidor

Projeto servidor do exemplo dos slides. O contrato `ClienteService.proto` é compilado pelo Maven; o servidor disponibiliza as duas operações gRPC na porta `50051`.

Na pasta `grpc-servidor`, compile:

```shell
mvn clean install
```

Inicie o servidor:

```shell
mvn exec:java -Dexec.mainClass=br.edu.iftm.tspi.sd.GrpcServer
```

Deixe esse terminal aberto e execute o cliente no projeto [`grpc-cliente`](../grpc-cliente).

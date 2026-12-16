# gRPC - aplicação cliente

Este projeto cliente usa o mesmo `ClienteService.proto` do [`grpc-servidor`](../grpc-servidor) e conecta-se a `localhost:50051` sem criptografia, como no slide.

Com o servidor já iniciado, abra outro terminal nesta pasta e execute:

```shell
mvn clean install
mvn exec:java -Dexec.mainClass=br.edu.iftm.cliente.GrpcClient
```

O cliente consulta o ID `1` e, em seguida, busca pelo nome `Cliente`.

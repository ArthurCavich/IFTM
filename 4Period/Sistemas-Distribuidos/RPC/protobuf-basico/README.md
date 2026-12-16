# Protobuf - exemplo prático

Este projeto segue o exemplo dos slides: o arquivo `Cliente.proto` usa o pacote `proto`, e a classe gerada `ClienteOuterClass` é compilada junto com `JsonVsProtobuf`.

## Pré-requisitos

- JDK 17 ou superior
- Maven
- `protoc` compatível com a biblioteca `protobuf-java` `3.25.5`

O `.proto` está em `src/main/java/proto/Cliente.proto`, como no material. A partir da pasta `protobuf-basico`, gere a classe Java:

```shell
protoc --java_out=src/main/java src/main/java/proto/Cliente.proto
```

Depois, compile o projeto:

```shell
mvn clean compile
```

Execute `proto.JsonVsProtobuf` pela IDE, ou gere o classpath com Maven e rode a classe. O programa imprime o JSON, a mensagem Protobuf e o tamanho de cada formato em bytes.

# Aula 08 — Operadores e expressões em Java

- `Atividade.java`: soma, subtração, multiplicação e divisão de inteiros, com proteção contra divisão por zero.
- `Atividadepratica02.java`: comparação relacional `estoque > 0`.
- `Atividadepratica03.java`: expressão lógica `clienteAtivo && valorCompra > 1000`.
- `Desafiodaaula.java`: recebe o valor da compra e a situação do cliente; aprova o desconto somente quando o cliente está ativo e a compra supera R$ 1.000,00.

O desafio aceita valores com ponto ou vírgula decimal, rejeita entradas não numéricas, negativas e não finitas e repete a solicitação até receber um valor válido.

## Compilar e executar

A partir desta pasta:

```bash
mkdir -p build
javac -encoding UTF-8 -d build Atividade.java Atividadepratica02.java Atividadepratica03.java Desafiodaaula.java
java -cp build Desafiodaaula
```

A precedência pode ser explicitada com parênteses. Em expressões compostas, comparações são avaliadas antes do operador lógico `&&`; use nomes claros e evite expressões longas.

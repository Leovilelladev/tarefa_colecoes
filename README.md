# Tarefa — Coleções

Exercício do módulo 12 de Java da EBAC.

## Partes da tarefa

1. Ler nomes separados por vírgula, ordenar em ordem alfabética e imprimir no console.
2. Ler pares no formato `nome-sexo`, separar em grupos masculino e feminino e imprimir os grupos.

As duas partes devem usar `split` e permanecer no mesmo projeto.

## Execução

Compile a classe:

```bash
javac -d out src/TarefaColecoes.java
```

Execute a ordenação de nomes informando o modo `nomes` e, depois, os nomes separados por vírgula:

```bash
java -cp out TarefaColecoes nomes
```

Execute a separação por sexo informando o modo `grupos` e, depois, os registros no formato `nome-sexo`:

```bash
java -cp out TarefaColecoes grupos
```

Sem argumento, o programa apresenta um menu para escolher a tarefa.

# Sistema de Gestão Escolar (SGE) 

## Estrutura do Projeto

```
src/main/java/
├── Main.java                  ← Ponto de entrada + dados de exemplo
├── model/
│   ├── Pessoa.java            ← Classe abstrata (herança)
│   ├── Endereco.java          ← Associação com Pessoa
│   ├── Aluno.java             ← extends Pessoa
│   ├── Professor.java         ← extends Pessoa
│   ├── Disciplina.java        ← Entidade de disciplina
│   └── Matricula.java         ← Notas, frequência e situação final
├── service/
│   └── SistemaEscolar.java    ← Repositório central (Singleton)
└── ui/
    ├── Console.java           ← Leitura segura (Scanner encapsulado)
    └── Menu.java              ← Interface do/while + switch
```

## Conceitos Aplicados

| Conceito                  | Onde                                         |
|---------------------------|----------------------------------------------|
| Classe abstrata           | `Pessoa` (base para `Aluno` e `Professor`)   |
| Herança                   | `Aluno extends Pessoa`, `Professor extends Pessoa` |
| Encapsulamento            | Todos os atributos privados + getters/setters |
| Associação entre classes  | `Pessoa → Endereco`, `Disciplina → Professor`, `Matricula → Disciplina` |
| Arrays                    | `double[] notas` em `Matricula` (4 bimestres)|
| Coleções                  | `ArrayList<Aluno>`, `ArrayList<Matricula>`    |
| Enum                      | `Matricula.Situacao` (APROVADO, REPROVADO...)  |
| Operadores lógicos        | Cálculo de situação em `Matricula.getSituacao()`|
| do/while + switch         | Menu principal e sub-menus em `Menu.java`     |
| Scanner encapsulado       | Classe `Console` com validações              |
| Singleton                 | `SistemaEscolar.getInstancia()`              |



## Regras de Negócio

### Situação do Aluno
| Condição                                   | Situação            |
|--------------------------------------------|---------------------|
| Frequência < 75%                           | Reprovado por Falta |
| Média ≥ 6,0 e frequência ≥ 75%            | Aprovado            |
| 4,0 ≤ Média < 6,0 e frequência ≥ 75%     | Em Recuperação      |
| Média < 4,0 e frequência ≥ 75%            | Reprovado por Nota  |
| Menos de 4 notas lançadas                  | Em Andamento        |

# Controle de Veículos (console)

Exemplo para a disciplina de POO. Requer **Java 17 ou superior**.

## Como executar

    cd src
    javac -encoding UTF-8 *.java
    java Main

Em uma IDE (IntelliJ, Eclipse, NetBeans), copie os arquivos de `src` para o projeto e execute `Main`.
No terminal do Windows, se os acentos aparecerem errados, o problema é a codificação do console.

## Onde está cada conceito

| Conceito | Onde ver |
|---|---|
| Classes e encapsulamento | `Veiculo`, `Motorista` |
| Interface e polimorfismo | `Identificavel` |
| Enum com atributos e métodos | `CategoriaCNH`, `CategoriaVeiculo` |
| ArrayList como banco em memória | `Repositorio` |
| HashMap | `Main.relatorioPorCategoria` |
| Generics (classe e método) | `Repositorio<T>`, `Entrada.lerEnum` |
| Scanner | `Entrada` |
| Associação 1 para N | `Motorista` possui vários `Veiculo` |


![diagrama.png](diagrama.png)

## Regras

- Placa e número da CNH não podem se repetir.
- Um motorista pode ter vários veículos; cada veículo tem no máximo um motorista.
- A CNH precisa ser compatível com o veículo (B < C < D < E).
- Os dados se perdem ao fechar o programa.

## Sugestões de exercícios

1. Criar a opção de excluir veículo (lembre-se de desfazer o vínculo).
2. Validar o formato da placa.
3. Trocar a busca do `Repositorio` por um `HashMap<String, T>` e comparar.
4. Incluir motos e a categoria A (o que precisa mudar em `permite`?).

# Projeto A3 - Cadastro de Colaboradores e Folha de Pagamento

Projeto da disciplina de **Programação Orientada a Objetos (POO)** do curso de Engenharia de Software da **Uniritter**.

O sistema, feito em **Java**, cadastra colaboradores de diferentes tipos e calcula o salário final de cada um, tudo por um menu interativo no console.

## Funcionalidades

- Cadastro de colaboradores de três tipos: **Padrão**, **Comissionado** e **Produção**
- Cálculo do salário final de cada colaborador
- Menu interativo no console (opções numeradas e `0` para sair)
- Validação das entradas do usuário

## Conceitos de POO utilizados

- **Herança:** `ColaboradorPadrao`, `ColaboradorComissionado` e `ColaboradorProducao` herdam de `Colaborador`
- **Encapsulamento:** atributos privados com acesso por métodos
- **Coleções:** colaboradores armazenados em um `ArrayList`
- Salário base definido como constante (R$ 2.000,00)

## Estrutura do projeto

```
src/
├── Colaborador.java               # Classe base
├── ColaboradorPadrao.java         # Colaborador com salário padrão
├── ColaboradorComissionado.java   # Colaborador com comissão
├── ColaboradorProducao.java       # Colaborador pago por produção
└── Principal.java                 # Menu e execução do programa
```

## Como executar

1. Tenha o **JDK** instalado (Java 17 ou superior recomendado).
2. Clone o repositório:
   ```bash
   git clone https://github.com/santosspedroo/Projeto-A3.git
   ```
3. Abra a pasta no **IntelliJ IDEA**.
4. Execute a classe `Principal.java`.

## Autor

**Pedro Silveira dos Santos**
Engenharia de Software - Uniritter
GitHub: [@santosspedroo](https://github.com/santosspedroo)
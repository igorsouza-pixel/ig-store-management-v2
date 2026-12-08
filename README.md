# IG STORE MANAGEMENT V2.0

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![Status](https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge)
![Version](https://img.shields.io/badge/Version-2.0-blue?style=for-the-badge)

## Sobre o projeto

O IG STORE MANAGEMENT V2.0 é um sistema de gerenciamento de lojas desenvolvido em Java, utilizando os princípios da Programação Orientada a Objetos (POO).

O projeto representa uma evolução da primeira versão do sistema, substituindo a estrutura procedural por uma arquitetura organizada em camadas, com separação de responsabilidades, reutilização de código e persistência de dados.

Seu objetivo é simular operações comerciais de uma loja, permitindo o gerenciamento de produtos, clientes, estoque, vendas e faturamento.

## Funcionalidades

### Gerenciamento de produtos

- Cadastro de produtos
- Listagem de produtos
- Busca por ID
- Edição de produtos
- Remoção de produtos
- Consulta de estoque
- Cálculo do valor total do estoque

### Gerenciamento de clientes

- Cadastro de clientes
- Listagem de clientes
- Busca por ID
- Edição de informações
- Remoção de clientes
- Validação de dados cadastrais

### Gerenciamento de vendas

- Registro de vendas
- Associação entre clientes e produtos
- Atualização automática do estoque
- Cálculo do valor da venda
- Histórico de vendas
- Registro de data e hora
- Consulta de faturamento

### Formas de pagamento

- PIX
- Cartão
- Dinheiro

As formas de pagamento são representadas por classes específicas, utilizando herança, abstração, interfaces e polimorfismo.

O sistema registra a modalidade de pagamento, sem realizar transações financeiras reais.

### Persistência de dados

- Salvamento automático
- Carregamento automático ao iniciar
- Serialização de objetos
- Armazenamento local em arquivo
- Tratamento de exceções de leitura e gravação

## Tecnologias utilizadas

- Java
- Java Collections Framework
- ArrayList
- Java IO
- Java NIO
- LocalDateTime
- Git
- GitHub
- Visual Studio Code

## Conceitos aplicados

- Programação Orientada a Objetos
- Classes e objetos
- Encapsulamento
- Herança
- Polimorfismo
- Abstração
- Interfaces
- Construtores
- Getters e setters
- Tratamento de exceções
- Expressões lambda
- Serialização de objetos
- Separação de responsabilidades
- Arquitetura em camadas
- Operações CRUD

## Estrutura do projeto

```text
ig-store-management-v2/
├── src/
│   ├── App.java
│   ├── model/
│   │   ├── Cliente.java
│   │   ├── Produto.java
│   │   ├── Venda.java
│   │   └── pagamento/
│   │       ├── FormaPagamento.java
│   │       ├── Pagamento.java
│   │       ├── PagamentoPix.java
│   │       ├── PagamentoCartao.java
│   │       └── PagamentoDinheiro.java
│   ├── service/
│   │   ├── ClienteService.java
│   │   ├── ProdutoService.java
│   │   └── VendaService.java
│   ├── repository/
│   │   ├── ArquivoRepository.java
│   │   └── DadosLoja.java
│   └── view/
│       └── Menu.java
├── .gitignore
└── README.md
```

## Arquitetura

| Camada | Responsabilidade |
|---|---|
| Model | Entidades e representação dos dados |
| Service | Regras de negócio e gerenciamento das operações |
| Repository | Persistência e recuperação dos dados |
| View | Interface de interação pelo terminal |
| App | Inicialização do sistema |

## Como executar

### Pré-requisitos

- JDK 17 ou superior
- Git
- Terminal ou IDE com suporte a Java

Clone o repositório:

```bash
git clone https://github.com/igorsouza-pixel/ig-store-management-v2.git
```

Acesse a pasta:

```bash
cd ig-store-management-v2
```

Abra o projeto no Visual Studio Code e execute o arquivo:

```text
src/App.java
```

Também é possível compilar e executar pelo terminal:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/App.java
java -cp out App
```

A pasta de armazenamento local será criada automaticamente durante o salvamento dos dados.

## Menu principal

```text
================================
      IG STORE SYSTEM V2.0
================================

===== PRODUTOS =====
01 - Cadastrar produto
02 - Listar produtos
03 - Buscar produto
04 - Editar produto
05 - Remover produto
06 - Consultar estoque

===== CLIENTES =====
07 - Cadastrar cliente
08 - Listar clientes
09 - Buscar cliente
10 - Editar cliente
11 - Remover cliente

===== VENDAS =====
12 - Registrar venda
13 - Histórico de vendas
14 - Consultar faturamento

00 - Sair do sistema
================================
```

## Validações e testes

O sistema passou por 43 cenários de testes manuais planejados, divididos entre validações e testes funcionais finais.

| Categoria | Resultado |
|---|---|
| Testes de validação | 23/23 aprovados |
| Testes funcionais finais | 20/20 aprovados |
| Total | 43/43 aprovados |

Entre os cenários testados estão:

- IDs duplicados
- Entradas numéricas inválidas
- Campos obrigatórios vazios
- Preços e quantidades negativas
- Estoque insuficiente
- Clientes e produtos inexistentes
- Formas de pagamento inválidas
- Operações de cadastro, edição e exclusão
- Persistência após reiniciar o sistema
- Consistência do estoque e faturamento

## Evolução do projeto

| Característica | V1.0 | V2.0 |
|---|---|---|
| Programação procedural | Sim | Não |
| Orientação a objetos | Não | Sim |
| Arquitetura em camadas | Não | Sim |
| Encapsulamento | Não | Sim |
| Herança e polimorfismo | Não | Sim |
| Interfaces | Não | Sim |
| Persistência | Arquivos TXT | Serialização |
| Formas de pagamento | Não | Sim |

Versão anterior:
[IG STORE MANAGEMENT V1.0](https://github.com/igorsouza-pixel/ig-store-management)

## Limitações atuais

Este projeto possui finalidade educacional e utiliza uma interface de terminal com armazenamento local.

Não possui integração financeira real, banco de dados, autenticação ou testes automatizados.

## Melhorias futuras

- Integração com MySQL
- JDBC
- Spring Boot
- Desenvolvimento de API REST
- Testes automatizados com JUnit
- Autenticação e autorização
- Interface gráfica ou web
- Utilização de BigDecimal para valores monetários
- Relatórios gerenciais

## Autor

**Igor Souza**

Estudante de Análise e Desenvolvimento de Sistemas, com foco em desenvolvimento back-end e Java.

- [LinkedIn](https://www.linkedin.com/in/igor-souza-048281450/)
- [GitHub](https://github.com/igorsouza-pixel)

---

Projeto desenvolvido com foco no aprendizado prático de Java, orientação a objetos e engenharia de software.
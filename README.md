# 💰 Controle Financeiro Pessoal (CLI)

Aplicação de linha de comando desenvolvida em **Java** para gerenciamento de receitas e despesas pessoais, aplicando Programação Orientada a Objetos (POO), precisão decimal em valores monetários com `BigDecimal`, tipagem forte com `enum`, manipulação de datas com `java.time.LocalDate` e filtragem dinâmica de registros.

## 📋 Sobre o Projeto
O projeto foi desenvolvido no contexto acadêmico de Ciência da Computação para praticar modelagem de domínio em Java, organização de classes e regras de negócio no terminal — evitando problemas clássicos de arredondamento de ponto flutuante (`double`/`float`) em cálculos financeiros ao utilizar `BigDecimal`.

## ✨ Funcionalidades
- **Cadastro de lançamentos:** registro de receitas e despesas com descrição, valor, data e tipo.
- **Classificação por `enum`:** padronização do tipo de movimentação (`RECEITA` e `DESPESA`), reduzindo erros de digitação e facilitando validações.
- **Precisão monetária:** uso de `BigDecimal` para soma, subtração e cálculo de saldo sem perda de precisão decimal.
- **Controle de datas:** manipulação de datas com `LocalDate` para registro cronológico e consultas por período.
- **Filtros e relatórios no console:** visualização de movimentações filtradas por tipo ou período, além de resumo consolidado com total de receitas, total de despesas e saldo atual.
- **Menu interativo:** loop de navegação via `Scanner` com tratamento de opções inválidas.

## 🏗️ Arquitetura e Conceitos Aplicados
- **Programação Orientada a Objetos:** separação de responsabilidades entre entidade de lançamento, enumeração de tipo, lógica de gerenciamento/cálculo e interface de linha de comando.
- **Coleções:** armazenamento dinâmico de registros em `ArrayList` e filtragem condicional.
- **Boas práticas numéricas e temporais:** `BigDecimal` (evitando imprecisão binária de `double`) e `LocalDate` (API moderna de datas do Java).

## 📁 Estrutura do Projeto
```text
controle-financeiro-cli/
├── src/
│   ├── TipoLancamento.java
│   ├── Lancamento.java
│   ├── ControleFinanceiro.java
│   └── Main.java
└── README.md
```

## ⚙️ Pré-requisitos
- **Java JDK** (versão 17 ou superior recomendada) instalado e configurado no `PATH`.
- Terminal (macOS Terminal, Linux ou Windows Prompt/PowerShell).

## 🚀 Como Executar

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/pedrofergomes/controle-financeiro-cli.git
   ```
2. **Acesse a pasta do projeto:**
   ```bash
   cd controle-financeiro-cli
   ```
3. **Compile os arquivos-fonte Java:**
   ```bash
   mkdir -p bin
   javac -d bin src/*.java
   ```
4. **Execute a aplicação:**
   ```bash
   java -cp bin Main
   ```

## 🔮 Melhorias Futuras
- Exportação e importação de lançamentos em CSV ou JSON.
- Persistência em arquivo local ou banco de dados relacional (SQL).
- Relatórios mensais consolidados e metas de gastos por categoria.

## 👨‍💻 Autor
**Pedro Fernandes Gomes**  
Estudante de Ciência da Computação (UNIESP) e Desenvolvedor Web  
- LinkedIn: [linkedin.com/in/pedrofergomes](https://www.linkedin.com/in/pedrofergomes/)
- GitHub: [github.com/pedrofergomes](https://github.com/pedrofergomes)
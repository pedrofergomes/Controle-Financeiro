import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ControleFinanceiro controle = new ControleFinanceiro();
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    consultarPorId();
                    break;
                case 4:
                    alterar();
                    break;
                case 5:
                    excluir();
                    break;
                case 6:
                    filtrarPorTipo();
                    break;
                case 7:
                    consultarPorPeriodo();
                    break;
                case 8:
                    exibirResumo();
                    break;
                case 0:
                    System.out.println("\nEncerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n==========================================");
        System.out.println("     CONTROLE FINANCEIRO PESSOAL");
        System.out.println("==========================================");
        System.out.println("1 - Cadastrar lançamento");
        System.out.println("2 - Listar lançamentos");
        System.out.println("3 - Consultar por identificador");
        System.out.println("4 - Alterar lançamento");
        System.out.println("5 - Excluir lançamento");
        System.out.println("6 - Filtrar por tipo");
        System.out.println("7 - Consultar por período");
        System.out.println("8 - Exibir resumo financeiro");
        System.out.println("0 - Sair");
        System.out.println("==========================================");
    }

    private static void cadastrar() {
        System.out.println("\n--- NOVO LANÇAMENTO ---");
        String descricao = lerTextoNaoVazio("Descrição: ");
        BigDecimal valor = lerValorPositivo("Valor (R$): ");
        LocalDate data = lerData("Data (dd/MM/yyyy): ");
        TipoLancamento tipo = lerTipo();
        Categoria categoria = lerCategoria();

        Lancamento l = controle.adicionarLancamento(descricao, valor, data, tipo, categoria);
        System.out.println("Lançamento cadastrado com sucesso! ID gerado: " + l.getId());
    }

    private static void listar() {
        System.out.println("\n--- LISTA DE LANÇAMENTOS ---");
        ArrayList<Lancamento> lista = controle.listarLancamentos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum lançamento cadastrado.");
        } else {
            for (Lancamento l : lista) {
                System.out.println(l);
            }
        }
    }

    private static void consultarPorId() {
        System.out.println("\n--- CONSULTAR POR ID ---");
        int id = lerInteiro("Informe o ID do lançamento: ");
        Lancamento l = controle.buscarPorId(id);
        if (l == null) {
            System.out.println("Lançamento com ID " + id + " não encontrado.");
        } else {
            System.out.println(l);
        }
    }

    private static void alterar() {
        System.out.println("\n--- ALTERAR LANÇAMENTO ---");
        int id = lerInteiro("Informe o ID do lançamento que deseja alterar: ");
        Lancamento existente = controle.buscarPorId(id);
        if (existente == null) {
            System.out.println("Lançamento com ID " + id + " não encontrado.");
            return;
        }

        System.out.println("Dados atuais: " + existente);
        String novaDescricao = lerTextoNaoVazio("Nova descrição: ");
        BigDecimal novoValor = lerValorPositivo("Novo valor (R$): ");
        LocalDate novaData = lerData("Nova data (dd/MM/yyyy): ");
        TipoLancamento novoTipo = lerTipo();
        Categoria novaCategoria = lerCategoria();

        controle.alterarLancamento(id, novaDescricao, novoValor, novaData, novoTipo, novaCategoria);
        System.out.println("Lançamento alterado com sucesso!");
    }

    private static void excluir() {
        System.out.println("\n--- EXCLUIR LANÇAMENTO ---");
        int id = lerInteiro("Informe o ID do lançamento que deseja excluir: ");
        if (controle.excluirLancamento(id)) {
            System.out.println("Lançamento excluído com sucesso!");
        } else {
            System.out.println("Lançamento com ID " + id + " não encontrado.");
        }
    }

    private static void filtrarPorTipo() {
        System.out.println("\n--- FILTRAR POR TIPO ---");
        TipoLancamento tipo = lerTipo();
        ArrayList<Lancamento> filtrados = controle.filtrarPorTipo(tipo);
        if (filtrados.isEmpty()) {
            System.out.println("Nenhum lançamento encontrado para o tipo " + tipo + ".");
        } else {
            for (Lancamento l : filtrados) {
                System.out.println(l);
            }
        }
    }

    private static void consultarPorPeriodo() {
        System.out.println("\n--- CONSULTAR POR PERÍODO ---");
        LocalDate inicio = lerData("Data inicial (dd/MM/yyyy): ");
        LocalDate fim = lerData("Data final (dd/MM/yyyy): ");

        if (inicio.isAfter(fim)) {
            System.out.println("Erro: A data inicial não pode ser posterior à data final.");
            return;
        }

        ArrayList<Lancamento> filtrados = controle.consultarPorPeriodo(inicio, fim);
        if (filtrados.isEmpty()) {
            System.out.println("Nenhum lançamento encontrado nesse período.");
        } else {
            for (Lancamento l : filtrados) {
                System.out.println(l);
            }
        }
    }

    private static void exibirResumo() {
        System.out.println("\n--- RESUMO FINANCEIRO ---");
        BigDecimal receitas = controle.calcularTotalReceitas();
        BigDecimal despesas = controle.calcularTotalDespesas();
        BigDecimal saldo = controle.calcularSaldo();

        System.out.printf("Total de Receitas : R$ %10.2f%n", receitas);
        System.out.printf("Total de Despesas : R$ %10.2f%n", despesas);
        System.out.printf("Saldo Atual       : R$ %10.2f%n", saldo);
    }

    // --- MÉTODOS AUXILIARES DE LEITURA E VALIDAÇÃO ---

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite um número inteiro.");
            }
        }
    }

    private static String lerTextoNaoVazio(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("A descrição não pode ficar vazia!");
        }
    }

    private static BigDecimal lerValorPositivo(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(",", ".");
            try {
                BigDecimal valor = new BigDecimal(entrada);
                if (valor.compareTo(BigDecimal.ZERO) > 0) {
                    return valor;
                }
                System.out.println("O valor deve ser maior que zero!");
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número válido (ex: 150.50).");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return LocalDate.parse(entrada, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida! Use o formato dd/MM/yyyy (ex: 25/11/2026).");
            }
        }
    }

    private static TipoLancamento lerTipo() {
        while (true) {
            System.out.println("Tipo: 1 - RECEITA | 2 - DESPESA");
            int op = lerInteiro("Escolha o tipo: ");
            if (op == 1) return TipoLancamento.RECEITA;
            if (op == 2) return TipoLancamento.DESPESA;
            System.out.println("Opção inválida! Escolha 1 ou 2.");
        }
    }

    private static Categoria lerCategoria() {
        Categoria[] categorias = Categoria.values();
        while (true) {
            System.out.println("Categorias disponíveis:");
            for (int i = 0; i < categorias.length; i++) {
                System.out.println((i + 1) + " - " + categorias[i]);
            }
            int op = lerInteiro("Escolha a categoria: ");
            if (op >= 1 && op <= categorias.length) {
                return categorias[op - 1];
            }
            System.out.println("Categoria inválida! Escolha um número da lista.");
        }
    }
}

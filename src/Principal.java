import java.util.ArrayList; // a lista onde vamos guardar os colaboradores.
import java.util.Scanner;   // lê o que a pessoa digita no teclado.

//CLASSE PRINCIPAL

public class Principal {

    // Estas duas variáveis ficam FORA do main e são "static" para que possam ser usadas em qualquer método da classe Principal.

    static Scanner teclado = new Scanner(System.in);

    // ARRAYLIST = uma lista que cresce sozinha conforme adicionamos itens.
    // <Colaborador> diz que a lista guarda objetos do tipo Colaborador.
    // Como as classes Padrão, Comissionado e Produção HERDAM de Colaborador,
    // os três tipos cabem dentro da mesma lista.
    static ArrayList<Colaborador> colaboradores = new ArrayList<Colaborador>();

    public static void main(String[] args) {

        int opcao = -1;

        // MENU INTERATIVO

        while (opcao != 0) {
            System.out.println();
            System.out.println("===== MENU =====");
            System.out.println("1 - Cadastrar Colaborador Padrão");
            System.out.println("2 - Cadastrar Colaborador Comissionado");
            System.out.println("3 - Cadastrar Colaborador Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("5 - Exibir Resumo da Folha");
            System.out.println("0 - Sair do Programa");
            System.out.print("Escolha uma opção: ");

            opcao = teclado.nextInt();

            // SWITCH/CASE: executa o bloco do número escolhido.
            // O "break" evita que o Java continue executando os próximos cases.
            switch (opcao) {
                case 1:
                    cadastrarPadrao();
                    break;
                case 2:
                    cadastrarComissionado();
                    break;
                case 3:
                    cadastrarProducao();
                    break;
                case 4:
                    gerarFolha();
                    break;
                case 5:
                    exibirResumo();
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    // roda se a pessoa digitar um número que não está no menu
                    System.out.println("Opção inválida!");
            }
            teclado.nextLine(); // limpar a linha antes de voltar para o menu, para não pular a leitura do próximo nome.
        }
    }

    // CADASTROS

    public static void cadastrarPadrao() {
        System.out.println("--- Cadastro de Colaborador Padrão ---");
        int matricula = lerMatricula();
        String nome = lerNome();
        ColaboradorPadrao c = new ColaboradorPadrao(matricula, nome);
        // add() coloca o objeto no final da lista
        colaboradores.add(c);
        System.out.println("Colaborador cadastrado!");
    }

    public static void cadastrarComissionado() {
        System.out.println("--- Cadastro de Colaborador Comissionado ---");
        int matricula = lerMatricula();
        String nome = lerNome();
        System.out.print("Valor de vendas: ");
        double vendas = teclado.nextDouble();
        while (vendas < 0) {
            System.out.print("Não pode ser negativo. Digite de novo: ");
            vendas = teclado.nextDouble();
        }
        System.out.print("Percentual de comissão (0 a 100): ");
        double percentual = teclado.nextDouble();
        while (percentual < 0 || percentual > 100) {
            System.out.print("Digite um valor entre 0 e 100: ");
            percentual = teclado.nextDouble();
        }
        ColaboradorComissionado c =
                new ColaboradorComissionado(matricula, nome, vendas, percentual);
        colaboradores.add(c);
        System.out.println("Colaborador cadastrado!");
    }

    public static void cadastrarProducao() {
        System.out.println("--- Cadastro de Colaborador Produção ---");
        int matricula = lerMatricula();
        String nome = lerNome();
        System.out.print("Quantidade de peças: ");
        int pecas = teclado.nextInt(); // peças é número inteiro
        while (pecas < 0) {
            System.out.print("Não pode ser negativo. Digite de novo: ");
            pecas = teclado.nextInt();
        }
        System.out.print("Valor por peça: ");
        double valorPeca = teclado.nextDouble();
        while (valorPeca < 0) {
            System.out.print("Não pode ser negativo. Digite de novo: ");
            valorPeca = teclado.nextDouble();
        }
        ColaboradorProducao c = new ColaboradorProducao(matricula, nome, pecas, valorPeca);
        colaboradores.add(c);
        System.out.println("Colaborador cadastrado!");
    }

    // LEITURA DE DADOS

    public static int lerMatricula() {
        System.out.print("Matrícula: ");
        int matricula = teclado.nextInt();

        // Matrícula precisa ser maior que zero.
        while (matricula <= 0) {
            System.out.print("A matrícula deve ser maior que zero. Digite de novo: ");
            matricula = teclado.nextInt();
        }

        // nextLine() para limpar a linha antes de ler o nome.
        teclado.nextLine();

        return matricula;
    }

    // "public static String" = o método devolve um texto.
    public static String lerNome() {
        System.out.print("Nome completo: ");
        String nome = teclado.nextLine();

        // trim() tira espaços do começo e do fim; se sobrar texto vazio, pede de novo.
        // equals("") compara textos (em String NÃO se usa == para comparar).
        while (nome.trim().isEmpty()) {
            System.out.print("O nome não pode ficar vazio. Digite de novo: ");
            nome = teclado.nextLine();
        }
        return nome;
    }

    // FOLHA DE PAGAMENTO E RESUMO

    public static void gerarFolha() {
        // size() devolve quantos itens existem na lista.
        if (colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
        } else {
            System.out.println("===== FOLHA DE PAGAMENTO =====");
            for (int i = 0; i < colaboradores.size(); i++) {
                // get(i) pega o objeto da posição i da lista.
                Colaborador c = colaboradores.get(i);
                c.exibirDados();
                System.out.println("------------------------------");
            }
        }
    }

    public static void exibirResumo() {
        if (colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
        } else {
            System.out.println("===== RESUMO DA FOLHA =====");
            System.out.println("Quantidade de colaboradores: " + colaboradores.size());
            System.out.printf("Soma total da folha: R$ %.2f%n", calcularTotalFolha());
            System.out.printf("Média salarial: R$ %.2f%n", calcularMedia());
        }
    }

    // Soma o salário final de todos os colaboradores da lista.
    public static double calcularTotalFolha() {
        double total = 0; // começa em zero e vai acumulando
        for (int i = 0; i < colaboradores.size(); i++) {
            // Cada colaborador calcula o seu próprio salário final
            // (polimorfismo de novo: cada tipo usa a sua fórmula).
            total = total + colaboradores.get(i).calcularSalarioFinal();
        }
        return total;
    }

    public static double calcularMedia() {
        return calcularTotalFolha() / colaboradores.size();
    }
}
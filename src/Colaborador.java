/* CLASSE BASE (SUPERCLASSE): Colaborador.
 * Esta é a classe "mãe". Tudo que TODO colaborador tem em comum fica aqui.
 */
public class Colaborador {

    // CONSTANTE
    // "static final" = valor fixo que nunca muda durante o programa.
    // O enunciado pede que o salário base de R$ 2.000,00 seja uma constante.
    public static final double SALARIO_BASE = 2000.00;

    // ATRIBUTOS
    private int matricula;
    private String nome;
    private double salarioBase;

    // CONSTRUTOR
    public Colaborador(int matricula, String nome) {
        // "this.matricula" = o atributo da classe.
        // "matricula"      = o valor que chegou como parâmetro.
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = SALARIO_BASE;
    }

    // O salário base só tem get porque ele é fixo para todos.
    public double getSalarioBase() {
        return salarioBase;
    }

    // Devolve um texto dizendo qual é o tipo do colaborador.
    public String tipo() {
        return "Padrão";
    }

    // Devolve o salário final do colaborador. Na classe mãe, é só o salário base.
    public double calcularSalarioFinal() {
        return salarioBase;
    }

    // Mostra matrícula, nome, tipo e salário base. As classes filhas vão,
    // substituir este método para acrescentar o que for necessário.
    public void exibirDados() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + tipo());
        System.out.printf("Salário Base: R$ %.2f%n", salarioBase);
    }
}
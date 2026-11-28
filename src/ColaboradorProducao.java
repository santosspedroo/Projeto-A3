/*   Regras do enunciado:
 *   produtividade = quantidadePecas x valorPorPeca
 *   salário final = salário base + produtividade
 */
public class ColaboradorProducao extends Colaborador {

    // ATRIBUTOS EXTRAS (só existem no colaborador de produção).
    private int quantidadePecas;
    private double valorPorPeca;

    // CONSTRUTOR
    public ColaboradorProducao(int matricula, String nome, int quantidadePecas, double valorPorPeca) {
        super(matricula, nome); // dados da classe mãe
        this.quantidadePecas = quantidadePecas; // dados só desta classe
        this.valorPorPeca = valorPorPeca;       // dados só desta classe
    }

    // Exemplo: 300 peças x R$ 2,50 cada = R$ 750,00
    public double calcularProdutividade() {
        return quantidadePecas * valorPorPeca;
    }

    // Substitui o da classe mãe, somando a produtividade ao salário base.
    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularProdutividade();
    }

    @Override
    public String tipo() {
        return "Produção";
    }

    // Reaproveita o da mãe e acrescenta a produtividade e o salário final.
    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Produtividade: R$ %.2f%n", calcularProdutividade());
        System.out.printf("Salário Final: R$ %.2f%n", calcularSalarioFinal());
    }
}
/*   Regras do enunciado:
 *   comissão      = valorVendas x percentualComissao / 100
 *   salário final = salário base + comissão
 */
public class ColaboradorComissionado extends Colaborador {

    // ATRIBUTOS EXTRAS (só existem no comissionado), também private porque só esta classe pode mexer neles.
    private double valorVendas;
    private double percentualComissao;

    // CONSTRUTOR
    // Recebe os dados da mãe (matrícula e nome) e os dados extras.
    public ColaboradorComissionado(int matricula, String nome, double valorVendas, double percentualComissao) {
        // Primeiro mandamos matrícula e nome para a classe mãe guardar,
        // O super(...) precisa ser sempre a PRIMEIRA linha do construtor.
        super(matricula, nome);

        // Depois guardamos os atributos que são só desta classe.
        this.valorVendas = valorVendas;
        this.percentualComissao = percentualComissao;
    }

    // Exemplo: vendas de 4000 com 10% de comissão -> 4000 x 10 / 100 = 400
    public double calcularComissao() {
        return valorVendas * percentualComissao / 100;
    }

    // Substitui (@Override) o método da classe mãe, que só devolvia o
    // salário base. Aqui somamos a comissão.
    // getSalarioBase() é usado porque o atributo salarioBase é private na classe mãe e não pode ser acessado diretamente.
    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularComissao();
    }

    // Texto do tipo que aparece na folha de pagamento.
    @Override
    public String tipo() {
        return "Comissionado";
    }

    // Reaproveita o da mãe (super) e acrescenta a comissão e o salário final.
    @Override
    public void exibirDados() {
        super.exibirDados(); // matrícula, nome, tipo e salário base
        System.out.printf("Comissão: R$ %.2f%n", calcularComissao());
        System.out.printf("Salário Final: R$ %.2f%n", calcularSalarioFinal());
    }
}
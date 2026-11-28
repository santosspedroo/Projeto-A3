/*  O colaborador padrão NÃO tem atributos extras, e o salário final dele,
 *  é só o salário base. Por isso quase nada precisa ser escrito aqui.
 */
public class ColaboradorPadrao extends Colaborador {

    // CONSTRUTOR
    public ColaboradorPadrao(int matricula, String nome) {
        super(matricula, nome);
    }

    // Substitui exibirDados() para completar com o salário final.
    @Override
    public void exibirDados() {
        // super.exibirDados() executa a versão da classe mãe, que mostra
        // matrícula, nome, tipo e salário base. Assim não repetimos código.
        super.exibirDados();

        // Aqui mostramos o salário final, que é só o salário base, mas poderia ser diferente nas classes filhas.
        System.out.printf("Salário Final: R$ %.2f%n", calcularSalarioFinal());
    }
}
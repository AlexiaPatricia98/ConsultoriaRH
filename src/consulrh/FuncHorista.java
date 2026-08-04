
package consulrh;


public class FuncHorista extends Funcionario {
    private double horasTrabalhadas;
    private double valorHora;

    public FuncHorista(String nome, String cpf, String endereco, String telefone, String setor, double horasTrabalhadas, double valorHora) {
        super(nome, cpf, endereco, telefone, setor);
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularPagamento() {
        return horasTrabalhadas * valorHora;
    }

    @Override
    public void aplicarAumento(double percentual) {
        // O aumento para o horista reflete no valor da hora do trabalhador
        this.valorHora += this.valorHora * (percentual / 100);
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Tipo: Horista | Valor/Hora: R$ " + valorHora + " | Horas: " + horasTrabalhadas);
    }
}
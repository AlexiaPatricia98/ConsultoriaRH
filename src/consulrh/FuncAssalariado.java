
package consulrh;


public class FuncAssalariado extends Funcionario {
    
private double salarioMensal;    


    // Construtor
public FuncAssalariado(String nome, String cpf, String endereco, String telefone, String setor, double salarioMensal) {
        super(nome, cpf, endereco, telefone, setor);
        this.salarioMensal = salarioMensal;   
    }
    // Met. Abst
    @Override
    public double calcularPagamento() {
        return salarioMensal;
    }
    
    // Metodo aplicar o AUMENTO
    @Override
    public void aplicarAumento(double percentual) {
        salarioMensal += salarioMensal * (percentual / 100);
    }
    
    @Override
    public void mostrarDados() {
    super.mostrarDados();
    System.out.println("Tipo: Assalariado | Salario Mensal: R$ " + String.format("%.2f", salarioMensal));
}
    
    // Get e Set (encapsulamento)
    public double getSalarioMensal() {
        return salarioMensal;
    }
    
    public void setSalarioMensal(double salarioMensal) {
        this.salarioMensal = salarioMensal;
    }
}
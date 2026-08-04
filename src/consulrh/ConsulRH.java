
package consulrh;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ConsulRH {
    //CLASSE Main 
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner (System.in);
        List<Funcionario> listaFuncionario = new ArrayList(); // organiza a lista de objetos
        
        System.out.println("=== CADASTRO DE FUNCIONARIOS");
        
        for (int i = 0; i < 10; i++){
        System.out.println("\nDeseja cadastrar (1)Assalariado, (2)Horista ou (0)Sair?");
        int opcao = entrada.nextInt();
        entrada.nextLine();
        
        if (opcao == 0) break;  
        
            System.out.println("Nome: ");       String nome = entrada.nextLine();
            System.out.println("CPF: ");        String cpf = entrada.nextLine();
            System.out.println("Endereco: ");   String endereco = entrada.nextLine();
            System.out.println("Telefone: ");   String telefone = entrada.nextLine();
            System.out.println("Setor: ");      String setor = entrada.nextLine();
            
            if (opcao == 1) {
                System.out.println("Salario Mensal: ");
                double sal = entrada.nextDouble();
                listaFuncionario.add(new FuncAssalariado(nome,cpf,endereco,telefone,setor,sal));
                } else if (opcao == 2){
                System.out.println("Horas Trabalhadas: ");
                double horas = entrada.nextDouble();
                System.out.println("Valor da Hora: ");
                double valor = entrada.nextDouble();
                listaFuncionario.add(new FuncHorista(nome,cpf,endereco,telefone,setor,horas, valor));
            }
    } 
        // Mostrar os pagamentos iniciais de cada trabalhador
        System.out.println("\n=== LISTAGEM DE PAGAMENTOS ===");
        for (Funcionario f : listaFuncionario) {
        f.mostrarDados();
        System.out.println("Pagamento Atual: R$ " + String.format("%.2f", f.calcularPagamento()));
        System.out.println("---"); // 
}
        // Para Aplicar  o AUMENTO
        System.out.print("\nDigite o percentual de aumento geral (%): ");
        double perc = entrada.nextDouble();

        System.out.println("\n=== PAGAMENTOS APOS AUMENTO DE " + perc + "% ===");
        for (Funcionario f : listaFuncionario) {
            f.aplicarAumento(perc);
            System.out.println("Funcionario: " + f.getNome() + " | Novo Pagamento: R$ " + String.format("%.2f", f.calcularPagamento()));
        }

        entrada.close();
    }           
}

package consulrh;

public abstract class Funcionario {
    private String nome;
    private String cpf;
    private String endereco;
    private String telefone;
    private String setor;
    
    
    // Construtor    
public Funcionario(String nome, String cpf, String endereco, String telefone, String setor){    
    this.nome = nome;
    this.cpf = cpf;
    this.endereco = endereco;
    this.telefone = telefone;
    this.setor = setor;
    }
    
    // Met. Abst
    public abstract double calcularPagamento();
    public abstract void aplicarAumento(double percentual);
    
    public void mostrarDados(){
    System.out.println("\n --- Dados do Funcionario ---");
    System.out.println("Nome: " + nome);          
    System.out.println("CPF: " + cpf);             
    System.out.println("Endereco: " + endereco);   
    System.out.println("Telefone: " + telefone);   
    System.out.println("Setor: " + setor);        
}
    
    // Get e Set 
    public String getNome(){return nome;}
    public void setNome(String nome) { this.nome = nome; }
    public String getCPF(){return cpf;}
    public void setCPF(String cpf) { this.cpf = cpf; }
    public String getEndereco(){return endereco;}
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getTelefone(){return telefone;}
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getSetor(){return setor;}
    public void setSetor(String setor) { this.setor = setor; }
    
}
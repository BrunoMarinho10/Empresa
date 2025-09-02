import java.util.Scanner;

public class Main
{
    public static void main(String[] args){
    
    Scanner le = new Scanner(System.in);
    Funcionario[] funcionario = new Funcionario[3];
    
    System.out.println("Cadastramentos dos funcinários: ");
    
    for (int i = 0; i < funcionario.length; i++){
        System.out.println("Cadastro do " + (i +1) + "° funcionário "  );
        
        System.out.print("Nome do funcionário: ");
        String nome = le.nextLine();
        
        System.out.print("Cargo: ");
        String cargo = le.nextLine();
        
        
        double totalVendas;
        if(cargo.equalsIgnoreCase("Vendedor") || cargo.equalsIgnoreCase("Vendedora") ){
            System.out.print("Qual o total de vendas do funcionário?  ");
            totalVendas = le.nextDouble();
            le.nextLine();
        }
        else{
            totalVendas = 0;
        }
        
        System.out.print("Qual o salário base para esse funcionário: ");
        double salarioBase = le.nextDouble();
        le.nextLine();
        
        System.out.print("Quantidade de filhos do funcionário: ");
        int qntdFilhos = le.nextInt();
        le.nextLine();
        
        System.out.print("Quantos anos de casa o funcionário tem: ");
        int tempoDeCasa = le.nextInt();
        le.nextLine();
        
        System.out.print("O funcionário é trabalhador noturno? (Sim/Não) ");
        String resposta = le.nextLine();
        
        
        boolean noturno = resposta.equalsIgnoreCase("Sim");
        
        System.out.println("--------------------------------------------"  );
        
        funcionario[i] =  new Funcionario (nome, cargo, salarioBase, qntdFilhos, tempoDeCasa, totalVendas, noturno);   
    }
    
    Empresa emp = new Empresa(funcionario);
    
    for (int i = 0; i < funcionario.length; i++){
        System.out.println("Salário liquído do funcionário " + (funcionario[i].getNome() + ": R$ " + funcionario[i].calcularSalarioLiquido()));         
    }
    
    System.out.println("A empresa gasta R$ " + emp.gastoTotalSalarial() + " com o pagamento salárial de todos os funcionários.");
    
    System.out.println("Funcionário com maior salário: " + emp.maiorSalario().getNome());
    
    System.out.println("O gasto da empresa com quinquênios é: R$ " + emp.gastoTotalQuinquenios());
      
} 
}
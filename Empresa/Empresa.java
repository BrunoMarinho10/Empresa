public class Empresa
{
    public Funcionario[] funcionarios = new Funcionario[3];
    
    public Empresa(Funcionario[] funcionarios) {
        this.funcionarios = funcionarios;
    }  
    
    public Funcionario maiorSalario(){
        int i = 0;
        int indiceMaiorSalario = 0;
        double maiorSalario = funcionarios[i].calcularSalarioLiquido();
        
        for(i = 1; i < funcionarios.length; i++){
            if (funcionarios[i].calcularSalarioLiquido() > maiorSalario){
                maiorSalario = funcionarios[i].calcularSalarioLiquido();
                indiceMaiorSalario = i;
            }   
        }
        return funcionarios[indiceMaiorSalario];        
    }
    
    public double gastoTotalSalarial(){
        double gastoTotal = 0;
        
        for(int i = 0; i < funcionarios.length; i++){
            gastoTotal += funcionarios[i].calcularSalarioLiquido();
        }
        return gastoTotal;       
    }
    
    public double gastoTotalQuinquenios(){
        double gastoTotal = 0;

        for(int i = 0; i < funcionarios.length; i++){
            if(funcionarios[i].getTempoDeCasa() >= 5)
            {
                int quinquenio = funcionarios[i].getTempoDeCasa() / 5;
                gastoTotal += (quinquenio * 500);
            } 
        }
        return gastoTotal;
    }       
}

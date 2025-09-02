public class Funcionario
{
    private String nome;
    private String cargo;
    private double salarioBase;
    private int qntdFilhos;
    private int tempoDeCasa;
    private double totalEmVendas;
    private boolean ehTrabalhadorNorturno;
    
    public Funcionario (String nome, String cargo, double salarioBase, int qntdFilhos, int tempoDeCasa, double totalEmVendas, boolean trueOrFalse){
        this.nome = nome;
        this.cargo= cargo;
        this.salarioBase = salarioBase;
        this.qntdFilhos = qntdFilhos;
        this.tempoDeCasa = tempoDeCasa;
        this.totalEmVendas = totalEmVendas;
        this.ehTrabalhadorNorturno = trueOrFalse;
    }
    
    public String getNome() {
        return nome;
    }
    public void setNome(String novoNome) {
        if (!nome.equals("") && nome != null && nome.contains(" ")){
            this.nome = novoNome;
        }
    }
    
    public String getCargo(){
        return cargo;
    }
    public void setCargo(String novoCargo){
        this.cargo = novoCargo;
    }
    
    public double getSalarioBase(){
        return salarioBase;
    }
    public void setSalarioBase(double novoSalarioBase){
        this.salarioBase = novoSalarioBase;
    }
    
    public int getQntdFilhos(){
        return qntdFilhos;
    }
    public void setQntdFilhos(int novaQntdFilhos){
        if (qntdFilhos >= 0){
        this.qntdFilhos = novaQntdFilhos;
        }
    }
    
    public int getTempoDeCasa(){
        return tempoDeCasa;
    }
    public void setTempoDeCasa(int novoTempoDeCasa){
        this.tempoDeCasa = novoTempoDeCasa;
    } 
    
    public double getTotalEmVendas(){
        return totalEmVendas;
    }
    public void setTotalEmVendas(double totalEmVendas){
        this.totalEmVendas = totalEmVendas;
    }
    
    public void setEhTrabalhadorNorturno(boolean ehTrabalhadorNorturno){
        this.ehTrabalhadorNorturno = ehTrabalhadorNorturno;
    }
        public void setEhTrabalhadorNorturno(String ehTrabalhadorNorturno){
        this.ehTrabalhadorNorturno = ehTrabalhadorNorturno.equalsIgnoreCase("Sim");
    }
    public boolean getEhTrabalhadorNorturno(){
        return ehTrabalhadorNorturno;
    }
    

    public double inss(){
        return salarioBase * 0.13;
    }
    
    public double bonusFamilia(){
        if(qntdFilhos <= 3){
            return qntdFilhos * 50;
        }else{
            return 150;
        }
        // return qntdFilhos >=3? qntdFilhos * 50 : 150
    }
        
    public double bonusNoturno(){
        if (ehTrabalhadorNorturno){
            return salarioBase; 
        }else{
            return 0;
        }
    }
    
    public double bonusQuinquenio(){
        return ((tempoDeCasa - (tempoDeCasa % 5))/5) * 500;
    }
    
    public double bonusVendas() {
    return totalEmVendas * 0.03;
    //return cargo.equalsIgnoreCase("Vendedor")? totalEmVendas * 0.03 : 0;
    }
    
    public double bonusInsalubridade(){
        if (getCargo().equalsIgnoreCase("Segurança") || getCargo().equalsIgnoreCase("Professor") || getCargo().equalsIgnoreCase("Professora")){ 
            return salarioBase * 0.03;
        }
        return 0;
    }
    
    
    public double bonusChefia(){
        if (cargo.equalsIgnoreCase("Chefe")){
            return salarioBase * 0.05;          
        }
        // return cargo.equalsIgnoreCase("Chefe")?salarioBase * 0.05 : 0;
        return 0;    
    }
    
        public double calcularSalarioLiquido(){
        double salarioLiquido = this.salarioBase - inss() + bonusChefia() + bonusFamilia() + bonusVendas() + bonusNoturno() + bonusQuinquenio() + bonusInsalubridade();       
        return salarioLiquido;
    } 
}

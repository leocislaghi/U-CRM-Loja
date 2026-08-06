package crm.loja;
public class Alimento extends Produto {
    
    private String validade;
    
    public String getValidade() {
        return validade;
    }
    
    public void setValidade(String validade) {
        this.validade = validade;
    }
    
    public void verificarValidade() {
        System.out.println("Validade do produto: " + validade);
    }
    
    @Override
    public void Apresentar() {
        super.Apresentar();
        
        System.out.println("Validade: " + validade);
    }
     
}

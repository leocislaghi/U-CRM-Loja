package crm.loja;
public class Smartphone extends Eletronico {
    
    private String marca;
    private double tela;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTela() {
        return tela;
    }

    public void setTela(double tela) {
        this.tela = tela;
    }
    
     
    @Override
    public void Apresentar() {
        super.Apresentar();
        System.out.println("Marca do Smartphone: " + marca);
        System.out.println("Tamanho da tela: " + tela + " polegadas");
        
    }


}

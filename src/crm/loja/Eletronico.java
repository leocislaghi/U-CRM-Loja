package crm.loja;
public class Eletronico extends Produto{
    
    private int garantia;
    

    public void setGarantia(int garantia) {
        this.garantia = garantia;     
        }

    public int getGarantia() {
        return garantia;
    }
    
    public void calcularGarantiaRestante(int mesesDecorridos) {
        int restante = garantia - mesesDecorridos;
        
        if (restante > 0) {
            System.out.println("Restam " + restante + " meses de garantia.");
        } else {
            System.out.println("O produto não está mais coberto pela garantia.");
        }
    }
    
    @Override
    public void Apresentar() {
        super.Apresentar();
        
        System.out.println("Garantia: " + garantia + " meses");
    }
    
}

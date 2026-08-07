package crm.loja;
public class CRMLoja {
    public static void main(String[] args) {
   
        Produto produto = new Produto();
        
        produto.setNome("Notebook");
        produto.setPreco(3500);
        produto.setQuantidade(20);
      
        produto.Vender(5);
        produto.reporEstoque(10);
        
        System.out.println(produto.getQuantidade());
        
       produto.Apresentar();
       
       //Aqui acaba a parte da classe produto
       
       //Aqui começa a parte da classe alimento
       Alimento arroz = new Alimento();
       
       arroz.setNome("Arroz");
       arroz.setPreco(30);
       arroz.setQuantidade(50);
       arroz.setValidade("19/12/2026");
       
       arroz.Vender(2);
       
       arroz.Apresentar();
              
       //Aqui acaba a parte da classe alimento
       //Aqui começa a parte da classe eletronico
       Eletronico mouse = new Eletronico();
       
       mouse.setNome("Mouse sem fio");
       mouse.setPreco(80);
       mouse.setQuantidade(30);
       
       mouse.Vender(5);
       
       mouse.Apresentar();
       //Aqui acaba a parte da classe eletronico
       Smartphone iphone = new Smartphone();
       
       iphone.setNome("Apple Iphone 17");
       iphone.setPreco(5500);
       iphone.setQuantidade(4);
       iphone.setMarca("Iphone");
       iphone.setTela(6.8);
       iphone.setGarantia(12);
       
       iphone.Apresentar();
    }
    
}

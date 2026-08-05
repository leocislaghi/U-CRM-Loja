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
    }
    
}

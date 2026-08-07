package crm.loja;
public class Produto {
    
    public String nome; 
    public double preco;
    public int quantidade;
    private Fornecedor fornecedor;
    
    public void Vender(double pagamento) {

    if (quantidade <= 0) {
        System.out.println("Estoque insuficiente!");
    } else if (pagamento < preco) {
        System.out.println("Pagamento insuficiente!");
    } else {
        quantidade--;
        System.out.println("Venda realizada com sucesso!");
    }

}
    
    public void Vender(double pagamento, double desconto) {

    double valorFinal = preco - desconto;
    
    if (desconto < 0 || desconto > preco) {
        System.out.println("Desconto inválido.");
        return;
    }
    if (quantidade <= 0) {
        System.out.println("Estoque insuficiente!");
    } else if (pagamento < valorFinal) {
        System.out.println("Pagamento insuficiente!");
    } else {
        quantidade--;
        System.out.println("Venda realizada com desconto!");
    }

}
    
    public void reporEstoque(int quantidadeReposicao) {
    if (quantidadeReposicao > 0) {
        quantidade += quantidadeReposicao;
        System.out.println("Estoque atualizado");
    } else{
        System.out.println("Quantidade Inválida ");
    }
    
    }
    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
  
    public void Apresentar(){
        System.out.println("===PRODUTO===");    
        System.out.println("Nome: "+ nome);
        System.out.println("Preco: "+ preco);
        System.out.println("Quantidade: "+ quantidade);
        
    }
    
    public void setFornecedor(Fornecedor fornecedor) {
    this.fornecedor = fornecedor;
}
    
}

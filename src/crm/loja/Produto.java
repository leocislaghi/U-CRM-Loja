package crm.loja;
public class Produto {
    
    public String nome;
    public double preco;
    public int quantidade;
    
    public void Vender(int quantidadeVendida){
        
        if  (quantidadeVendida <= 0) {
            System.out.println("Quantidade Inválida");
        } else if (quantidadeVendida > quantidade) {
            System.out.println("Estoque insuficiente !");
        } else { 
            quantidade -= quantidadeVendida;
            System.out.println("Venda realizada com sucesso !");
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
    
    public String MostrarNomeProduto(){
        return nome;
    }
}

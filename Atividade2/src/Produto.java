public class Produto {

    private String nome;
    private double preco;
    private int quantidade;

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
        if(preco >= 0 ) {
            this.preco = preco;
        }else{
            System.out.println("Preço invalidado!!");
        }
    }
    public int getQuantidade(){
        return quantidade;
    }
    public void setQuantidade(int quantidade){
        if(quantidade >= 0){
            this.quantidade = quantidade;
        }else{
            System.out.println("Quantidade invalida");
        }
    }
    public void entradaEstoque(int qtd){
        if(qtd > 0){
            this.quantidade = this.quantidade + qtd;
        }else{
            System.out.println("A quanridade informada é negativa ou zero");
        }
    }
    public void saidaEstoque(int qtd){
        if (qtd > 0 && qtd <= quantidade){
            this.quantidade = this.quantidade - qtd;
        }else{
            System.out.println("Estoque insuficiente");
        }
    }
    public double valorTotalEmEstoque() {
        return preco * quantidade;
    }
}

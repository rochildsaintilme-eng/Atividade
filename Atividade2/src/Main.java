
void main() {
    Produto p = new Produto();

    p.setNome("Caneta");
    p.setPreco(10.0);
    p.setQuantidade(5);

    p.entradaEstoque(3);
    System.out.println(p.getQuantidade());

    p.saidaEstoque(2);
    System.out.println(p.getQuantidade());

    System.out.println(p.valorTotalEmEstoque());


}

// Classe Main
public class MainCarrinho {

    public static void main(String[] args) {

        // Criando objeto
        CarrinhoCompras carrinho = new CarrinhoCompras();

        // Adicionando itens
        carrinho.adicionarItemNoCarrinho("Arroz");
        carrinho.adicionarItemNoCarrinho("Feijão");
        carrinho.adicionarItemNoCarrinho("Macarrão");

        // Mostrando itens
        carrinho.mostrarItensDoCarrinho();

        // Quantidade de itens
        carrinho.mostrarQuantidadeItens();

        // Removendo item
        carrinho.removerItemDoCarrinho("Feijão");

        // Mostrando novamente
        carrinho.mostrarItensDoCarrinho();

        // Quantidade novamente
        carrinho.mostrarQuantidadeItens();
    }
}
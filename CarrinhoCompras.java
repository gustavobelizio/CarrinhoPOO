// Classe CarrinhoCompras
public class CarrinhoCompras {

    // Atributos
    private String item1;
    private String item2;
    private String item3;
    private int quantidadeItens;

    // Método construtor
    public CarrinhoCompras() {
        item1 = "";
        item2 = "";
        item3 = "";
        quantidadeItens = 0;
    }

    // Método para adicionar item
    public void adicionarItemNoCarrinho(String item) {

        if (item1.equals("")) {
            item1 = item;
            quantidadeItens++;
        } else if (item2.equals("")) {
            item2 = item;
            quantidadeItens++;
        } else if (item3.equals("")) {
            item3 = item;
            quantidadeItens++;
        } else {
            System.out.println("Carrinho cheio!");
        }
    }

    // Método para remover item
    public void removerItemDoCarrinho(String item) {

        if (item1.equals(item)) {
            item1 = "";
            quantidadeItens--;
            System.out.println(item + " removido.");
        } else if (item2.equals(item)) {
            item2 = "";
            quantidadeItens--;
            System.out.println(item + " removido.");
        } else if (item3.equals(item)) {
            item3 = "";
            quantidadeItens--;
            System.out.println(item + " removido.");
        } else {
            System.out.println("Item não encontrado.");
        }
    }

    // Método para mostrar itens
    public void mostrarItensDoCarrinho() {

        System.out.println("\nItens no carrinho:");

        if (!item1.equals("")) {
            System.out.println(item1);
        }

        if (!item2.equals("")) {
            System.out.println(item2);
        }

        if (!item3.equals("")) {
            System.out.println(item3);
        }

        if (quantidadeItens == 0) {
            System.out.println("Carrinho vazio.");
        }
    }

    // Método para mostrar quantidade
    public void mostrarQuantidadeItens() {
        System.out.println("\nQuantidade de itens: " + quantidadeItens);
    }
}
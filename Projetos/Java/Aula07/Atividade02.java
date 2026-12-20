public class Atividade02 {
    public static void main(String[] args) {
        String nomeProduto = "Notebook";
        double preco = 3500.00;
        int quantidadeEstoque = 10;
        boolean ativo = true;

        System.out.println("Produto: " + nomeProduto);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Estoque: " + quantidadeEstoque);
        System.out.println("Ativo: " + ativo);
    }
}

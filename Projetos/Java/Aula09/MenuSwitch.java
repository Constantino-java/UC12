public class MenuSwitch {
    public static void main(String[] args) {
        int opcao = 2;
        switch (opcao) {
            case 1 -> System.out.println("Novo Pedido");
            case 2 -> System.out.println("Consultar Pedido");
            case 3 -> System.out.println("Excluir Pedido");
            default -> System.out.println("Opção inválida");
        }
    }
}
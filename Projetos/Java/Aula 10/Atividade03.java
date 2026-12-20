public class Atividade03 {
    public static void main(String[] args) {
        int totalPedidos = 20;
        for (int pedido = 1; pedido <= totalPedidos; pedido++) {
            if (pedido % 2 == 0) System.out.println("Pedido " + pedido + " APROVADO PARA EXPEDIÇÃO");
        }
    }
}

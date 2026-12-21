public class Atividade03 {
    public static void main(String[] args) {
        for (int pedido = 1; pedido <= 20; pedido++) {
            if (pedido % 2 == 0) {
                System.out.println("PEDIDO " + pedido + " APROVADO PARA EXPEDIÇÃO");
            }
        }
    }
}
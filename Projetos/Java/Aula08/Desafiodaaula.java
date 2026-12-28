import java.util.NoSuchElementException;
import java.util.Scanner;

public class Desafiodaaula {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double valorCompra;
            while (true) {
                System.out.print("Valor da compra (R$): ");
                try {
                    valorCompra = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                    if (Double.isFinite(valorCompra) && valorCompra >= 0) {
                        break;
                    }
                } catch (NumberFormatException ignored) {
                    // Solicita novamente quando a entrada não for numérica.
                }
                System.out.println("Informe um valor válido e não negativo.");
            }

            String resposta;
            while (true) {
                System.out.print("Cliente está ativo? (S/N): ");
                resposta = scanner.nextLine().trim();
                if (resposta.equalsIgnoreCase("S") || resposta.equalsIgnoreCase("N")) {
                    break;
                }
                System.out.println("Resposta inválida. Digite S para sim ou N para não.");
            }

            boolean clienteAtivo = resposta.equalsIgnoreCase("S");
            boolean descontoAprovado = clienteAtivo && valorCompra > 1000.00;

            System.out.printf("Valor da compra: R$ %.2f%n", valorCompra);
            System.out.println("Cliente ativo: " + clienteAtivo);
            System.out.println("Desconto aprovado: " + descontoAprovado);
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Programa finalizado.");
        }
    }
}

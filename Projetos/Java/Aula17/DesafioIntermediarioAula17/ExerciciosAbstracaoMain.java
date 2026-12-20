import java.util.ArrayList;
import java.util.List;

public class ExerciciosAbstracaoMain {
    public static void main(String[] args) {
        List<Identificavel> identificaveis = new ArrayList<>();
        identificaveis.add(new ProdutoIdentificavel(101, "Mouse Gamer"));
        identificaveis.add(new ClienteIdentificavel(201, "Ana Souza"));
        for (Identificavel item : identificaveis) System.out.println(item.identificar());

        System.out.println("\n=== REGISTROS POLIMÓRFICOS ===");
        List<Registro> registros = new ArrayList<>();
        registros.add(new RegistroVenda(1, "Teclado Mecânico", 349.90));
        registros.add(new RegistroServico(2, "Instalação de SSD", 60));
        registros.add(new RegistroAcesso(3, "operador01", "Consulta de estoque"));
        for (Registro registro : registros) System.out.println(registro.resumir());

        System.out.println("\n=== TESTE DE CÓDIGO INVÁLIDO ===");
        try {
            new RegistroVenda(0, "Monitor", 899.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Entrada rejeitada: " + e.getMessage());
        }
    }
}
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

        System.out.println("\n=== TESTES DE ENTRADAS INVÁLIDAS ===");
        testar("Código inválido", () -> new RegistroVenda(0, "Monitor", 899.00));
        testar("Produto vazio", () -> new RegistroVenda(4, "   ", 899.00));
        testar("Valor inválido", () -> new RegistroVenda(5, "Monitor", Double.NaN));
        testar("Serviço vazio", () -> new RegistroServico(6, " ", 60));
        testar("Duração inválida", () -> new RegistroServico(7, "Instalação", 0));
        testar("Usuário vazio", () -> new RegistroAcesso(8, " ", "Consulta"));
        testar("Ação vazia", () -> new RegistroAcesso(9, "operador01", " "));
    }

    private static void testar(String caso, Runnable operacao) {
        try {
            operacao.run();
            throw new AssertionError("Falha no teste: a entrada deveria ter sido rejeitada (" + caso + ").");
        } catch (IllegalArgumentException e) {
            System.out.println("OK - " + caso + ": " + e.getMessage());
        }
    }
}

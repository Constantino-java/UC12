import java.util.ArrayList;
import java.util.List;

public class DesafioIntermediarioMain {
    public static void main(String[] args) {
        List<Comprovante> comprovantes = new ArrayList<>();
        comprovantes.add(new Venda(1001, "Ana Souza", "Mouse Gamer", 2, 199.90));
        comprovantes.add(new Venda(1002, "Bruno Lima", "Monitor 24\"", 1, 899.00));
        comprovantes.add(new Servico(2001, "Carla Mendes", "Instalação de SSD", 60, 120.00));
        comprovantes.add(new Servico(2002, "Diego Alves", "Configuração de Rede Wi-Fi", 90, 180.00));
        comprovantes.add(new Devolucao(3001, "Ana Souza", "Mouse Gamer", "Produto com defeito", 399.80));
        comprovantes.add(new Garantia(4001, "Bruno Lima", "Monitor 24\"", 365));

        gerarRelatorio(comprovantes);
        System.out.println("\n=== TESTES DE LISTA VAZIA E VALIDAÇÃO ===");
        gerarRelatorio(new ArrayList<>());
        executarTestesValidacao();
    }

    public static void gerarRelatorio(List<Comprovante> comprovantes) {
        System.out.println("=== CENTRAL DE COMPROVANTES TECHSTORE ===");
        if (comprovantes == null || comprovantes.isEmpty()) {
            System.out.println("Nenhum comprovante registrado.");
            return;
        }
        int indice = 1;
        for (Comprovante comprovante : comprovantes) {
            if (comprovante == null) throw new IllegalArgumentException("A lista não pode conter comprovantes nulos.");
            System.out.println(indice++ + ". " + comprovante.gerarDescricao());
        }
        System.out.println("Total de comprovantes emitidos: " + comprovantes.size());
    }

    private static void executarTestesValidacao() {
        try { new Venda(0, "Ana Souza", "Mouse Gamer", 1, 199.90); }
        catch (IllegalArgumentException e) { System.out.println("Bloqueado (venda inválida): " + e.getMessage()); }
        try { new Venda(1003, "Bruno Lima", "   ", 1, 50.00); }
        catch (IllegalArgumentException e) { System.out.println("Bloqueado (produto em branco): " + e.getMessage()); }
        try { new Venda(1004, "Bruno Lima", "Teclado", 0, 150.00); }
        catch (IllegalArgumentException e) { System.out.println("Bloqueado (quantidade inválida): " + e.getMessage()); }
        try { new Servico(2003, "Carla Mendes", "Limpeza interna", 0, 80.00); }
        catch (IllegalArgumentException e) { System.out.println("Bloqueado (duração inválida): " + e.getMessage()); }
        try { new Servico(2004, "Diego Alves", "Formatação", 60, -100.00); }
        catch (IllegalArgumentException e) { System.out.println("Bloqueado (valor inválido): " + e.getMessage()); }
        try { new Devolucao(3002, "Ana Souza", "Mouse", "Defeito", Double.NaN); }
        catch (IllegalArgumentException e) { System.out.println("Bloqueado (estorno inválido): " + e.getMessage()); }
        try { new Garantia(4002, "Bruno Lima", "Monitor", 0); }
        catch (IllegalArgumentException e) { System.out.println("Bloqueado (garantia inválida): " + e.getMessage()); }
    }
}

import java.util.ArrayList;
import java.util.List;

public class DesafioAvancadoMain {
    public static void main(String[] args) {
        executarTestesValidacao();

        List<ItemCatalogo> catalogo = new ArrayList<>();
        catalogo.add(new ProdutoFisico("Mouse Gamer", 199.90, 12));
        catalogo.add(new ProdutoFisico("Monitor 24\"", 899.00, 5));
        catalogo.add(new ServicoInstalacao("Instalação de SSD", 120.00, 60, "Laboratório"));
        catalogo.add(new ServicoInstalacao("Configuração de Rede Wi-Fi", 180.00, 90, "No local"));
        catalogo.add(new LicencaSoftware("Suíte de Produtividade Anual", 249.90, 12, 3));
        catalogo.add(new LicencaSoftware("Antivírus Corporativo", 159.90, 12, 5));
        System.out.println();
        gerarRelatorio(catalogo);
    }

    private static void executarTestesValidacao() {
        System.out.println("=== TESTES DE VALIDAÇÃO ===");
        testarEntradaInvalida(() -> new ProdutoFisico("   ", 50.0, 2));
        testarEntradaInvalida(() -> new ProdutoFisico("Teclado Mecânico", -10.0, 3));
        testarEntradaInvalida(() -> new ProdutoFisico("Cabo HDMI", 45.0, -5));
        testarEntradaInvalida(() -> new ServicoInstalacao("Instalação de Impressora", 90.0, 0, "Remoto"));
        testarEntradaInvalida(() -> new ServicoInstalacao("Montagem de PC", 200.0, 120, "Correios"));
        testarEntradaInvalida(() -> new LicencaSoftware("Backup em Nuvem", 99.90, 0, 1));
        testarEntradaInvalida(() -> new LicencaSoftware("Editor de Vídeo", 299.90, 12, 0));
    }

    private static void testarEntradaInvalida(Runnable acao) {
        try {
            acao.run();
            System.out.println("ERRO: uma entrada inválida foi aceita.");
        } catch (IllegalArgumentException e) {
            System.out.println("Entrada rejeitada: " + e.getMessage());
        }
    }

    public static double calcularSomaPrecos(List<ItemCatalogo> catalogo) {
        if (catalogo == null) throw new IllegalArgumentException("Catálogo não pode ser nulo.");
        double soma = 0.0;
        for (ItemCatalogo item : catalogo) {
            if (item == null) throw new IllegalArgumentException("Catálogo não pode conter itens nulos.");
            soma += item.getPreco();
            if (!Double.isFinite(soma)) throw new IllegalStateException("Soma dos preços excede o limite numérico.");
        }
        return soma;
    }

    public static void gerarRelatorio(List<ItemCatalogo> catalogo) {
        System.out.println("=== CATÁLOGO POLIMÓRFICO TECHSTORE ===");
        if (catalogo == null || catalogo.isEmpty()) {
            System.out.println("Nenhum item cadastrado no catálogo.");
            return;
        }
        int indice = 1;
        for (ItemCatalogo item : catalogo) {
            if (item == null) throw new IllegalArgumentException("Catálogo não pode conter itens nulos.");
            System.out.println(indice++ + ". " + item.apresentar());
        }
        System.out.println("Total de itens: " + catalogo.size());
        System.out.println("Soma dos preços unitários: " + ItemCatalogo.formatarMoeda(calcularSomaPrecos(catalogo)));
    }
}

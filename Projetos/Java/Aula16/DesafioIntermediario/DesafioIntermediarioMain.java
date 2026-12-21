import java.util.ArrayList;
import java.util.List;

public class DesafioIntermediarioMain {
    public static void main(String[] args) {
        List<ItemCatalogo> catalogo = new ArrayList<>();
        catalogo.add(new ProdutoFisico("Mouse Gamer", 199.90, 12));
        catalogo.add(new ProdutoFisico("Monitor 24\"", 899.00, 5));
        catalogo.add(new ServicoInstalacao("Instalação de SSD", 120.00, 60, "Laboratório"));
        catalogo.add(new ServicoInstalacao("Configuração de Rede Wi-Fi", 180.00, 90, "No local"));
        gerarRelatorio(catalogo);
    }

    public static void gerarRelatorio(List<ItemCatalogo> catalogo) {
        System.out.println("=== CATÁLOGO POLIMÓRFICO TECHSTORE ===");
        if (catalogo == null || catalogo.isEmpty()) {
            System.out.println("Nenhum item cadastrado no catálogo.");
            return;
        }

        validarCatalogo(catalogo);
        double somaPrecos = calcularSomaPrecos(catalogo);
        int indice = 1;
        for (ItemCatalogo item : catalogo) {
            System.out.println(indice++ + ". " + item.apresentar());
        }
        System.out.println("Total de itens: " + catalogo.size());
        System.out.println("Soma dos preços unitários: " + ItemCatalogo.formatarMoeda(somaPrecos));
    }

    static void validarCatalogo(List<ItemCatalogo> catalogo) {
        if (catalogo == null) {
            throw new IllegalArgumentException("O catálogo não pode ser nulo.");
        }
        for (ItemCatalogo item : catalogo) {
            if (item == null) {
                throw new IllegalArgumentException("O catálogo não pode conter itens nulos.");
            }
        }
    }

    static double calcularSomaPrecos(List<ItemCatalogo> catalogo) {
        validarCatalogo(catalogo);
        double somaPrecos = 0.0;
        for (ItemCatalogo item : catalogo) {
            somaPrecos += item.getPreco();
            if (!Double.isFinite(somaPrecos)) {
                throw new IllegalStateException("A soma dos preços excede o limite numérico.");
            }
        }
        return somaPrecos;
    }
}

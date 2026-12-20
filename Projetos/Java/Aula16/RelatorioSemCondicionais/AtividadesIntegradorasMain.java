import java.util.ArrayList;
import java.util.List;

public class AtividadesIntegradorasMain {
    public static void main(String[] args) {
        ItemCatalogo itemFisico = new ProdutoFisico("Mouse Gamer", 199.90, 12);
        ItemCatalogo itemServico = new ServicoInstalacao("Instalação de SSD", 120.00, 60, "Laboratório");

        System.out.println("=== 13.1 - VALIDAÇÃO INDIVIDUAL ===");
        System.out.println(itemFisico.apresentar());
        System.out.println(itemServico.apresentar());

        List<ItemCatalogo> catalogo = new ArrayList<>();
        catalogo.add(itemFisico);
        catalogo.add(new ProdutoFisico("Monitor 24\"", 899.00, 5));
        catalogo.add(itemServico);
        catalogo.add(new ServicoInstalacao("Configuração de Rede Wi-Fi", 180.00, 90, "No local"));

        System.out.println("\n=== 13.2 - RELATÓRIO POLIMÓRFICO ===");
        gerarRelatorio(catalogo);
    }

    public static void gerarRelatorio(List<ItemCatalogo> catalogo) {
        if (catalogo == null || catalogo.isEmpty()) {
            System.out.println("Nenhum item cadastrado no catálogo.");
            return;
        }
        int indice = 1;
        for (ItemCatalogo item : catalogo) {
            if (item == null) throw new IllegalArgumentException("Catálogo não pode conter itens nulos.");
            System.out.println((indice++) + ". " + item.apresentar());
        }
        System.out.println("Total de itens: " + catalogo.size());
    }
}

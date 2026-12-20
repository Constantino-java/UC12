import java.util.ArrayList;
import java.util.List;

public class DesafioAvancadoMain {
    public static void main(String[] args) {
        List<ItemCatalogo> catalogo = new ArrayList<>();
        catalogo.add(new ProdutoFisico("Mouse Gamer", 199.90, 12));
        catalogo.add(new ProdutoFisico("Monitor 24", 899.00, 5));
        catalogo.add(new ServicoInstalacao("Instalação de SSD", 120.00, 60, "Laboratório"));
        catalogo.add(new ServicoInstalacao("Configuração de Rede", 180.00, 90, "No local"));
        catalogo.add(new LicencaSoftware("Suíte de Produtividade", 249.90, 12, 3));
        catalogo.add(new LicencaSoftware("Antivírus Corporativo", 159.90, 12, 5));

        System.out.println("=== CATÁLOGO POLIMÓRFICO EVOLUTIVO ===");
        for (ItemCatalogo item : catalogo) {
            System.out.println(item.apresentar());
        }
        System.out.println("Total de itens: " + catalogo.size());
    }
}
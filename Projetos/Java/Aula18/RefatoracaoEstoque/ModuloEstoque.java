import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModuloEstoque {
    public static final int LIMITE_REPOSICAO_URGENTE = 4;
    public static final int LIMITE_ESTOQUE_CRITICO = 9;
    public static final int LIMITE_ESTOQUE_NORMAL = 20;

    public String classificarEstoque(int quantidade) {
        if (quantidade < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
        if (quantidade == 0) return "SEM ESTOQUE";
        if (quantidade <= LIMITE_REPOSICAO_URGENTE) return "REPOSIÇÃO URGENTE";
        if (quantidade <= LIMITE_ESTOQUE_CRITICO) return "ESTOQUE CRÍTICO";
        if (quantidade <= LIMITE_ESTOQUE_NORMAL) return "ESTOQUE NORMAL";
        throw new IllegalArgumentException("Quantidade acima da faixa definida para esta atividade.");
    }

    public List<String> gerarRelatorio(List<Produto> produtos) {
        if (produtos == null) throw new IllegalArgumentException("Lista de produtos não pode ser nula.");
        List<String> linhas = new ArrayList<>();
        for (Produto produto : produtos) {
            if (produto == null) throw new IllegalArgumentException("Lista não pode conter produto nulo.");
            linhas.add(produto.getNome() + " | estoque: " + produto.getEstoque()
                + " | status: " + classificarEstoque(produto.getEstoque()));
        }
        return Collections.unmodifiableList(linhas);
    }

    public static final class Produto {
        private final String nome;
        private final int estoque;

        public Produto(String nome, int estoque) {
            if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Nome do produto obrigatório.");
            if (estoque < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
            this.nome = nome.trim();
            this.estoque = estoque;
        }

        public String getNome() { return nome; }
        public int getEstoque() { return estoque; }
    }
}
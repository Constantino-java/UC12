package techstore.dao;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import techstore.model.Produto;

public class ProdutoEmMemoriaDAO implements ProdutoDAO {
    private final Map<Integer, Produto> produtos = new LinkedHashMap<>();

    @Override
    public void salvar(Produto produto) {
        if (produto == null) throw new IllegalArgumentException("Produto não pode ser nulo.");
        if (produtos.containsKey(produto.getCodigo())) {
            throw new IllegalArgumentException("Já existe produto com o código " + produto.getCodigo() + ".");
        }
        produtos.put(produto.getCodigo(), produto);
    }

    @Override
    public Optional<Produto> buscarPorCodigo(int codigo) {
        return Optional.ofNullable(produtos.get(codigo));
    }

    @Override
    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos.values());
    }
}
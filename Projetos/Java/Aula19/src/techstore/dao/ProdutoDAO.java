package techstore.dao;

import java.util.List;
import java.util.Optional;
import techstore.model.Produto;

public interface ProdutoDAO {
    void salvar(Produto produto);
    Optional<Produto> buscarPorCodigo(int codigo);
    List<Produto> listarTodos();
}
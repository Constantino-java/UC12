package techstore;

import techstore.dao.ProdutoDAO;
import techstore.dao.ProdutoEmMemoriaDAO;
import techstore.model.Produto;

public class ProdutoIntegracaoTestes {
    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoEmMemoriaDAO();
        Produto mouse = new Produto(201, "Mouse", 50.00, 5);
        dao.salvar(mouse);

        // Cenário 1: consulta encontra o produto cadastrado.
        verificar(dao.buscarPorCodigo(201).isPresent(), "Produto cadastrado deve ser encontrado.");

        // Cenário 2: venda válida calcula o total e reduz o estoque.
        double total = mouse.vender(2);
        verificar(total == 100.00, "Total da venda válida deve ser R$ 100,00.");
        verificar(mouse.getEstoque() == 3, "Venda válida deve reduzir estoque para 3.");

        // Cenário 3: venda acima do estoque é recusada e preserva o saldo.
        verificarExcecao(() -> mouse.vender(4), IllegalStateException.class);
        verificar(mouse.getEstoque() == 3, "Venda recusada não pode alterar o estoque.");

        // Cenário 4: quantidades inválidas são recusadas sem movimentar o estoque.
        verificarExcecao(() -> mouse.vender(0), IllegalArgumentException.class);
        verificarExcecao(() -> mouse.vender(-1), IllegalArgumentException.class);
        verificar(mouse.getEstoque() == 3, "Quantidade inválida não pode alterar o estoque.");

        // Cenário 5: código inexistente retorna Optional vazio.
        verificar(!dao.buscarPorCodigo(999).isPresent(), "Código inexistente deve retornar vazio.");

        // Cenário 6: código duplicado não pode sobrescrever o cadastro.
        verificarExcecao(() -> dao.salvar(new Produto(201, "Outro mouse", 30.00, 1)),
            IllegalArgumentException.class);
        verificar("Mouse".equals(dao.buscarPorCodigo(201).get().getNome()),
            "Cadastro original deve ser preservado.");

        // Cenário 7: produto com preço que causaria overflow não pode consumir estoque.
        Produto extremo = new Produto(202, "Produto extremo", Double.MAX_VALUE, 2);
        verificarExcecao(() -> extremo.vender(2), IllegalStateException.class);
        verificar(extremo.getEstoque() == 2, "Falha no total não pode alterar estoque.");

        // Cenário 8: DAO rejeita nulo e expõe listagem independente da coleção interna.
        verificarExcecao(() -> dao.salvar(null), IllegalArgumentException.class);
        verificar(dao.listarTodos().size() == 1, "Listagem deve conter o produto cadastrado.");
        dao.listarTodos().clear();
        verificar(dao.listarTodos().size() == 1, "Alterar a lista retornada não pode apagar o cadastro.");

        // Cenário 9: construtor rejeita campos inválidos, inclusive preço não finito ou não positivo.
        verificarExcecao(() -> new Produto(0, "Inválido", 10.0, 1), IllegalArgumentException.class);
        verificarExcecao(() -> new Produto(203, " ", 10.0, 1), IllegalArgumentException.class);
        verificarExcecao(() -> new Produto(204, "Preço inválido", Double.NaN, 1), IllegalArgumentException.class);
        verificarExcecao(() -> new Produto(206, "Preço infinito", Double.POSITIVE_INFINITY, 1), IllegalArgumentException.class);
        verificarExcecao(() -> new Produto(207, "Preço zero", 0.0, 1), IllegalArgumentException.class);
        verificarExcecao(() -> new Produto(205, "Estoque inválido", 10.0, -1), IllegalArgumentException.class);
        verificar("Mouse".equals(new Produto(208, "  Mouse  ", 10.0, 1).getNome()),
            "Nome do produto deve ser normalizado removendo espaços externos.");

        System.out.println("Todos os testes de integração do domínio e DAO passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError(mensagem);
    }

    private static void verificarExcecao(Runnable acao, Class<? extends RuntimeException> tipo) {
        try {
            acao.run();
        } catch (RuntimeException e) {
            if (tipo.isInstance(e)) return;
            throw new AssertionError("Exceção inesperada: " + e.getClass().getSimpleName(), e);
        }
        throw new AssertionError("Era esperada a exceção " + tipo.getSimpleName() + ".");
    }
}
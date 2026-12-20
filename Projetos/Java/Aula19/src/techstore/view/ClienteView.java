package techstore.view;

import techstore.model.Cliente;

public class ClienteView {
    public void exibirCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        System.out.println("Cliente #" + cliente.getCodigo());
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("E-mail: " + cliente.getEmail());
    }
}
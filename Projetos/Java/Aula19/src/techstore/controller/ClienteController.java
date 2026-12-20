package techstore.controller;

import techstore.model.Cliente;
import techstore.view.ClienteView;

public class ClienteController {
    private final ClienteView view;

    public ClienteController(ClienteView view) {
        if (view == null) throw new IllegalArgumentException("View de cliente não pode ser nula.");
        this.view = view;
    }

    public void consultarCliente(Cliente cliente) {
        view.exibirCliente(cliente);
    }
}
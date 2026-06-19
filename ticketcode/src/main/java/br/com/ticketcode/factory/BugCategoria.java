package br.com.ticketcode.factory;

class BugCategoria implements CategoriaTicket {

    @Override
    public String getNome() {
        return "Incidente";
    }

    @Override
    public String getDescricao() {
        return "Falha que impede ou prejudica uma função já existente no sistema";
    }

    @Override
    public int getPeso() {
        return 5;
    }
}

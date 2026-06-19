package br.com.ticketcode.factory;

class AcessoCategoria implements CategoriaTicket {

    @Override
    public String getNome() {
        return "Acesso";
    }

    @Override
    public String getDescricao() {
        return "Pedidos relacionados a login, perfil, senha ou liberação de permissões";
    }

    @Override
    public int getPeso() {
        return 3;
    }
}

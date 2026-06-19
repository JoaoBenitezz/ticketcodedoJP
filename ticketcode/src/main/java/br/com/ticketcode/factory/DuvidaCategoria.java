package br.com.ticketcode.factory;

class DuvidaCategoria implements CategoriaTicket {

    @Override
    public String getNome() {
        return "Orientação";
    }

    @Override
    public String getDescricao() {
        return "Solicitação de ajuda, instrução ou explicação sobre alguma rotina";
    }

    @Override
    public int getPeso() {
        return 1;
    }
}

package br.com.ticketcode.factory;

class InfraestruturaCategoria implements CategoriaTicket {

    @Override
    public String getNome() {
        return "Ambiente";
    }

    @Override
    public String getDescricao() {
        return "Ocorrências envolvendo servidor, rede, banco de dados ou ambiente de testes";
    }

    @Override
    public int getPeso() {
        return 4;
    }
}

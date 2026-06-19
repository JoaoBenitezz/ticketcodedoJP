package br.com.ticketcode.factory;

class MelhoriaCategoria implements CategoriaTicket {

    @Override
    public String getNome() {
        return "Evolução";
    }

    @Override
    public String getDescricao() {
        return "Ideia de ajuste, melhoria visual ou nova funcionalidade para o produto";
    }

    @Override
    public int getPeso() {
        return 2;
    }
}

package br.com.ticketcode.factory;

public class CategoriaTicketFactory {

    private CategoriaTicketFactory() {
    }

    public static CategoriaTicket criar(TipoCategoria tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Informe uma categoria válida para o chamado");
        }

        return switch (tipo) {
            case BUG -> new BugCategoria();
            case MELHORIA -> new MelhoriaCategoria();
            case DUVIDA -> new DuvidaCategoria();
            case ACESSO -> new AcessoCategoria();
            case INFRAESTRUTURA -> new InfraestruturaCategoria();
        };
    }
}

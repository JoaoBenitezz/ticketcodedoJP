package br.com.ticketcode;

import br.com.ticketcode.adapter.EmailNotificadorAdapter;
import br.com.ticketcode.adapter.NotificadorDeTicket;
import br.com.ticketcode.decorator.LogTicketDecorator;
import br.com.ticketcode.decorator.ServicoDeTicket;
import br.com.ticketcode.decorator.TicketServiceImpl;
import br.com.ticketcode.decorator.ValidacaoDuplicidadeDecorator;
import br.com.ticketcode.factory.CategoriaTicket;
import br.com.ticketcode.factory.CategoriaTicketFactory;
import br.com.ticketcode.factory.TipoCategoria;
import br.com.ticketcode.model.Ticket;
import br.com.ticketcode.observer.ConfirmacaoSolicitanteObserver;
import br.com.ticketcode.observer.FilaAtendimentoObserver;
import br.com.ticketcode.observer.MetricasObserver;
import br.com.ticketcode.observer.TicketEventPublisher;
import br.com.ticketcode.observer.TicketFacade;
import br.com.ticketcode.strategy.CalculadoraDeSLA;
import br.com.ticketcode.strategy.GerenciadorDeSLA;
import br.com.ticketcode.strategy.NivelUrgencia;
import br.com.ticketcode.strategy.SLAStrategyFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {

    private static final DateTimeFormatter FORMATO_PRAZO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        executarDemonstracao();
    }

    private static void executarDemonstracao() {
        cabecalho();

        CategoriaTicket categoriaIncidente = CategoriaTicketFactory.criar(TipoCategoria.BUG);
        CategoriaTicket categoriaAcesso = CategoriaTicketFactory.criar(TipoCategoria.ACESSO);
        demonstrarFactory(categoriaIncidente, categoriaAcesso);

        Ticket chamadoCritico = montarChamadoCritico();
        Ticket chamadoAcesso = montarChamadoAcesso();
        demonstrarBuilder(chamadoCritico, chamadoAcesso);

        String prazoCritico = demonstrarStrategy(chamadoCritico, chamadoAcesso);

        demonstrarAdapter(chamadoCritico, chamadoAcesso, prazoCritico);
        demonstrarDecorator(chamadoCritico, chamadoAcesso);
        demonstrarObserver(chamadoCritico, chamadoAcesso, categoriaIncidente, categoriaAcesso);

        System.out.println("\nDemonstração finalizada: os 6 padrões foram executados no fluxo da central de chamados.");
    }

    private static void demonstrarFactory(CategoriaTicket categoriaIncidente, CategoriaTicket categoriaAcesso) {
        secao("1. FACTORY METHOD - criação das categorias");

        imprimirCategoria(categoriaIncidente);
        imprimirCategoria(categoriaAcesso);
    }

    private static void demonstrarBuilder(Ticket chamadoCritico, Ticket chamadoAcesso) {
        secao("2. BUILDER - montagem dos chamados");

        System.out.println("Chamado completo:");
        System.out.println(chamadoCritico);
        System.out.println("Possui anexos? " + chamadoCritico.possuiAnexos());

        System.out.println("\nChamado simples:");
        System.out.println(chamadoAcesso);
    }

    private static String demonstrarStrategy(Ticket chamadoCritico, Ticket chamadoAcesso) {
        secao("3. STRATEGY - cálculo de prazo por urgência");

        GerenciadorDeSLA gerenciador = new GerenciadorDeSLA();
        CalculadoraDeSLA regraCritica = SLAStrategyFactory.criar(NivelUrgencia.CRITICO);
        CalculadoraDeSLA regraMedia = SLAStrategyFactory.criar(NivelUrgencia.MEDIO);

        gerenciador.exibirPrazo(chamadoCritico, regraCritica);
        gerenciador.exibirPrazo(chamadoAcesso, regraMedia);

        return regraCritica.calcularPrazo(LocalDateTime.now()).format(FORMATO_PRAZO);
    }

    private static void demonstrarAdapter(Ticket chamadoCritico, Ticket chamadoAcesso, String prazoCritico) {
        secao("4. ADAPTER - comunicação com serviço externo de e-mail");

        NotificadorDeTicket notificador = new EmailNotificadorAdapter();
        notificador.notificarAbertura(chamadoCritico, prazoCritico);
        System.out.println();
        notificador.notificarAbertura(chamadoAcesso, "aguardando triagem");
        System.out.println();
        notificador.notificarEncerramento(chamadoCritico.getNumeroTicket(), "correção aplicada no servidor de produção");
    }

    private static void demonstrarDecorator(Ticket chamadoCritico, Ticket chamadoAcesso) {
        secao("5. DECORATOR - validação e auditoria antes do registro");

        ServicoDeTicket servicoComRegras = new LogTicketDecorator(
                new ValidacaoDuplicidadeDecorator(
                        new TicketServiceImpl()
                )
        );

        System.out.println(servicoComRegras.registrar(chamadoCritico));
        System.out.println(servicoComRegras.registrar(chamadoAcesso));

        try {
            System.out.println("\nTeste de proteção contra duplicidade:");
            servicoComRegras.registrar(chamadoCritico);
        } catch (IllegalStateException erro) {
            System.out.println("Validação funcionou: " + erro.getMessage());
        }
    }

    private static void demonstrarObserver(Ticket chamadoCritico,
                                           Ticket chamadoAcesso,
                                           CategoriaTicket categoriaIncidente,
                                           CategoriaTicket categoriaAcesso) {
        secao("6. OBSERVER - notificações após abertura oficial");

        TicketEventPublisher publisher = new TicketEventPublisher();
        FilaAtendimentoObserver filaAtendimento = new FilaAtendimentoObserver();

        publisher.registrar(new ConfirmacaoSolicitanteObserver());
        publisher.registrar(filaAtendimento);
        publisher.registrar(new MetricasObserver());

        TicketFacade facade = new TicketFacade(publisher);

        facade.abrirTicket(chamadoCritico, NivelUrgencia.CRITICO, categoriaIncidente);
        facade.abrirTicket(chamadoAcesso, NivelUrgencia.MEDIO, categoriaAcesso);
        facade.abrirTicket(montarChamadoMelhoria(), NivelUrgencia.BAIXO,
                CategoriaTicketFactory.criar(TipoCategoria.MELHORIA));
        facade.abrirTicket(montarChamadoInfra(), NivelUrgencia.ALTO,
                CategoriaTicketFactory.criar(TipoCategoria.INFRAESTRUTURA));

        filaAtendimento.exibirFila();
    }

    private static Ticket montarChamadoCritico() {
        return new Ticket.Builder()
                .numeroTicket(101)
                .titulo("API de pagamento recusando transações")
                .descricao("Clientes não conseguem concluir compras acima de R$ 500,00")
                .emailSolicitante("ana.financeiro@empresa.com")
                .departamento("Financeiro")
                .versaoSistema("4.2.1")
                .anexos(List.of("print-erro-pagamento.png", "retorno-gateway.txt"))
                .urgente(true)
                .build();
    }

    private static Ticket montarChamadoAcesso() {
        return new Ticket.Builder()
                .numeroTicket(102)
                .titulo("Liberar acesso ao relatório de vendas")
                .descricao("Usuário precisa visualizar o painel mensal de vendas")
                .emailSolicitante("bruno.comercial@empresa.com")
                .departamento("Comercial")
                .build();
    }

    private static Ticket montarChamadoMelhoria() {
        return new Ticket.Builder()
                .numeroTicket(103)
                .titulo("Adicionar filtro por status na listagem")
                .descricao("Facilitar a busca por chamados abertos, pausados e concluídos")
                .emailSolicitante("carla.produto@empresa.com")
                .build();
    }

    private static Ticket montarChamadoInfra() {
        return new Ticket.Builder()
                .numeroTicket(104)
                .titulo("Ambiente de homologação instável")
                .descricao("Aplicação cai durante os testes de integração")
                .emailSolicitante("diego.ti@empresa.com")
                .urgente(true)
                .build();
    }

    private static void imprimirCategoria(CategoriaTicket categoria) {
        System.out.println("- " + categoria.getNome()
                + " | peso " + categoria.getPeso()
                + " | " + categoria.getDescricao());
    }

    private static void cabecalho() {
        System.out.println("=================================================");
        System.out.println(" CENTRAL DE CHAMADOS - DEMONSTRAÇÃO DE PADRÕES");
        System.out.println("=================================================");
    }

    private static void secao(String titulo) {
        System.out.println("\n>>> " + titulo + "\n");
    }
}

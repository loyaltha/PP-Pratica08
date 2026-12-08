package biblioteca;

public class Principal {
    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE BIBLIOTECA INICIADO ---\n");

        // Instanciando o Mediador central da biblioteca (Padrão Mediator)
        BibliotecaMediator mediadorBiblioteca = new SistemaBibliotecaMediator();

        // Criando itens do acervo
        Livro livro1 = new Livro("Padrões de Projeto", "Erich Gamma");
        Revista revista1 = new Revista("Ciência Hoje", 42);
        Enciclopedia enciclopedia1 = new Enciclopedia("Barsa", 1);

        int totalGeralAcervo = Livro.getTotalLivros() + Revista.getTotalRevistas() + Enciclopedia.getTotalEnciclopedias();

        System.out.println("\n--- RESUMO DO ACERVO ---");
        System.out.println("Total de livros cadastrados: " + Livro.getTotalLivros());
        System.out.println("Total de revistas cadastradas: " + Revista.getTotalRevistas());
        System.out.println("Total de enciclopédias cadastradas: " + Enciclopedia.getTotalEnciclopedias());
        System.out.println("Total geral de itens no acervo: " + totalGeralAcervo + "\n");

        // Criando as notificações base decoradas dinamicamente (Padrão Decorator + DIP)
        ServicoNotificacao notifAluno = new NotificacaoSMSDecorator(
                                            new NotificacaoConsole()
                                        );

        ServicoNotificacao notifProf = new NotificacaoLogDecorator(
                                           new NotificacaoWhatsAppDecorator(
                                               new NotificacaoSMSDecorator(
                                                   new NotificacaoEmail()
                                               )
                                           )
                                       );

        // Instanciando as Estratégias de Prazo (Padrão Strategy)
        EstrategiaPrazo prazoAluno = new PrazoPadraoAluno();
        EstrategiaPrazo prazoProf = new PrazoPadraoProfessor();
        EstrategiaPrazo prazoEstendido = new PrazoFeriasOuPesquisa();

        // Injetando Notificador, Mediator e Strategy nos usuários
        Aluno aluno1 = new Aluno("João Silva", 12345, notifAluno, mediadorBiblioteca, prazoAluno);
        Professor prof1 = new Professor("Marco Maciel", "Computação", notifProf, mediadorBiblioteca, prazoProf);

        // Aluguéis iniciais
        System.out.println("--- ALUGUÉIS ---");
        aluno1.alugar(livro1); // Prazo de 7 dias (PrazoPadraoAluno)
        System.out.println();

        prof1.alugar(revista1); // Prazo de 15 dias (PrazoPadraoProfessor)
        System.out.println();

        // Troca de estratégia em tempo de execução (ex: aluno entrou em projeto de pesquisa / período de férias)
        System.out.println("--- RENOVAÇÃO COM ALTERAÇÃO DE ESTRATÉGIA ---");
        aluno1.setEstrategiaPrazo(prazoEstendido);
        aluno1.alugar(livro1, true); // Novo prazo passa a ser 30 dias sem alterar a classe Aluno
        System.out.println();

        // Devolução
        System.out.println("--- DEVOLUÇÃO ---");
        prof1.devolver();
        System.out.println();

        // Testando a Interface (imprimirDados)
        System.out.println("--- DADOS DOS OBJETOS (Interface Imprimivel) ---");
        livro1.imprimirDados();
        revista1.imprimirDados();
        enciclopedia1.imprimirDados();
        System.out.println();

        aluno1.imprimirDados();
        System.out.println();

        prof1.imprimirDados();
    }
}
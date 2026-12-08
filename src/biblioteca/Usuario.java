package biblioteca;

public abstract class Usuario implements Imprimivel {
    protected String nome;
    private Emprestimo emprestimoAtivo;
    protected ServicoNotificacao notificador; // DIP
    protected BibliotecaMediator mediator;      // Padrão Mediator
    protected EstrategiaPrazo estrategiaPrazo;  // Padrão Strategy

    public Usuario(String nome, ServicoNotificacao notificador, BibliotecaMediator mediator, EstrategiaPrazo estrategiaPrazo) {
        this.nome = nome;
        this.notificador = notificador;
        this.mediator = mediator;
        this.estrategiaPrazo = estrategiaPrazo;
    }

    public int obterDiasDevolucao() {
        return this.estrategiaPrazo.calcularDiasDevolucao();
    }

    public void setEstrategiaPrazo(EstrategiaPrazo estrategiaPrazo) {
        this.estrategiaPrazo = estrategiaPrazo;
    }

    public EstrategiaPrazo getEstrategiaPrazo() {
        return estrategiaPrazo;
    }

    public boolean alugar(ItemEmprestavel item) {
        return this.mediator.solicitarEmprestimo(this, item);
    }

    public boolean alugar(ItemEmprestavel item, boolean renovacao) {
        if (renovacao) {
            return this.mediator.solicitarRenovacao(this, item);
        } else {
            return this.alugar(item);
        }
    }

    public void devolver() {
        this.mediator.solicitarDevolucao(this);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Emprestimo getEmprestimoAtivo() { return emprestimoAtivo; }
    public void setEmprestimoAtivo(Emprestimo emprestimoAtivo) { this.emprestimoAtivo = emprestimoAtivo; }

    public ServicoNotificacao getNotificador() { return notificador; }
    public void setNotificador(ServicoNotificacao notificador) { this.notificador = notificador; }

    public BibliotecaMediator getMediator() { return mediator; }
    public void setMediator(BibliotecaMediator mediator) { this.mediator = mediator; }
}
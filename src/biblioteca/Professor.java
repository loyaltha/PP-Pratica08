package biblioteca;

public class Professor extends Usuario {
    private String departamento;

    public Professor(String nome, String departamento, ServicoNotificacao notificador, BibliotecaMediator mediator, EstrategiaPrazo estrategiaPrazo) {
        super(nome, notificador, mediator, estrategiaPrazo);
        this.departamento = departamento;
    }

    @Override
    public void imprimirDados() {
        System.out.println("PROFESSOR | Nome: " + super.nome + " | Departamento: " + this.departamento);
        if (this.getEmprestimoAtivo() != null) {
            System.out.println("  -> Possui item alugado: " + this.getEmprestimoAtivo().getItem().getTitulo());
        } else {
            System.out.println("  -> Nenhum item alugado no momento.");
        }
    }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}
package biblioteca;

public class PrazoFeriasOuPesquisa implements EstrategiaPrazo {
    @Override
    public int calcularDiasDevolucao() {
        return 30;
    }
}
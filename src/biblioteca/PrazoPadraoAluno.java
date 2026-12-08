package biblioteca;

public class PrazoPadraoAluno implements EstrategiaPrazo {
    @Override
    public int calcularDiasDevolucao() {
        return 7;
    }
}
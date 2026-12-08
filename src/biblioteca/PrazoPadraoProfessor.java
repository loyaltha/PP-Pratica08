package biblioteca;

public class PrazoPadraoProfessor implements EstrategiaPrazo {
    @Override
    public int calcularDiasDevolucao() {
        return 15;
    }
}
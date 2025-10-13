public class PorcentagemOperacao implements Operacao{

    @Override
    public double executar(double a, double b) {
        return (a * b) / 100;
    }
}

public class CalcController{

    private double valorAtual = 0; // Valor atual da calculadora
    private String operador = ""; // Operador atual ( +, -, *, /, % )
    private boolean novoNumero = true; // Indica se o próximo número é um novo número

    private CalcService calcService = new CalcService();

    public String processarEntradas(String entrada, String valorDisplay){

        try {
            
            if(entrada.matches("[0-9\\.]")){ // Verifica se a entrada é um número ou ponto decimal
                if(novoNumero){
                    valorDisplay = entrada;
                    novoNumero = false;
                } else{
                    valorDisplay += entrada;
                }
            }
            if(entrada.equals("CE")){ // Verifica se a entrada é um operador De limpeza (C, CE)
                if (novoNumero) {
                    valorAtual = 0;
                    operador = "";
                    novoNumero = true;
                    return "";
                }
            }
            if(entrada.equals("=")){ // Verifica se a entrada é um operador de troca de sinal
                double valor2 = Double.parseDouble(valorDisplay); // Converte o valor do display para double
                Operacao op = getOperacao(operador); // Obtém a operação correspondente ao operador
                double resultado = calcService.calcular(valorAtual, valor2, op); // Realiza o cálculo ( valorAtual operador valor2 )
                valorAtual = resultado; // Atualiza o valor atual com o resultado
                novoNumero = true;//    Indica que o próximo número é um novo número
                return String.valueOf(resultado); // Retorna o resultado como string
            }
            if(entrada.matches("[\\+\\-X/]")){ // Verifica se a entrada é um operador matemático (+, -, *, /, %)
                operador = entrada; // Atualiza o operador atual
                valorAtual = Double.parseDouble(valorDisplay); // Atualiza o valor atual com o valor do display
                novoNumero = true; // Indica que o próximo número é um novo número
                return valorDisplay; // Retorna o valor do display
            }

        } catch (Exception e) {
            return "ERRO";
        }

        return valorDisplay;
    }

private Operacao getOperacao(String op) {
    switch (op) {
        case "+": return new AdicionarOperacao();
        case "-": return new SubtrairOperacao();
        case "X": return new MultiplicarOperacao();
        case "/": return new DividirOperacao();
        case "%": return new PorcentagemOperacao();
        default: throw new IllegalArgumentException("Operação inválida");
    }
 }

}

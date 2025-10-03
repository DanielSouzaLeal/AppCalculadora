import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

public class App {
    public static void main(String[] args) throws Exception {
        JFrame form = new JFrame("Aplicação Teste de Calculadora");
        form.setSize(600, 400);
        form.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        form.setLocationRelativeTo(null); // Centraliza a janela na tela
        form.setLayout(null);

        // Inserindo um JLabel
        JLabel lblNumeros = new JLabel("Números:");
        lblNumeros.setBounds(10, 20, 100, 30);
        form.add(lblNumeros);

        // Inserindo uma caixa de texto
        JTextField JtfNumeros = new JTextField();
        JtfNumeros.setBounds(120, 20, 200, 30);
        JtfNumeros.setToolTipText("Insira os números separados por +, -, X, /");
        form.add(JtfNumeros);

        // Inserindo o botão de somar
        JButton btnSomar = new JButton("Somar");
        btnSomar.setBounds(120, 60, 100, 30);
        form.add(btnSomar);
        btnSomar.addActionListener(e -> {
            String input = JtfNumeros.getText();
            String[] numerosStr = input.split("+");
            double soma = 0;
            for (String numStr : numerosStr) {
                try {
                    soma += Double.parseDouble(numStr.trim());
                } catch (NumberFormatException ex) {
                    // Ignorar entradas inválidas
                }
            }
            System.out.println("Soma: " + soma);
        });

        // Inserindo o botão de subtrair
        JButton btnSubtrair = new JButton("Subtrair");
        btnSubtrair.setBounds(230, 60, 100, 30);
        form.add(btnSubtrair);
        btnSubtrair.addActionListener(e -> {
            String input = JtfNumeros.getText();
            String[] numerosStr = input.split("-");
            double subtracao = 0;
            for (String numStr : numerosStr) {
                try {
                    subtracao -= Double.parseDouble(numStr.trim());
                } catch (NumberFormatException ex) {
                    // Ignorar entradas inválidas
                }
            }
            System.out.println("Subtração: " + subtracao);
        });

        // Inserindo o botão de multiplicar
        JButton btnMultiplicar = new JButton("Multiplicar");
        btnMultiplicar.setBounds(340, 60, 100, 30);
        form.add(btnMultiplicar);
        btnMultiplicar.addActionListener(e -> {
            String input = JtfNumeros.getText();
            String[] numerosStr = input.split("X");
            double multiplicacao = 1;
            for (String numStr : numerosStr) {
                try {
                    multiplicacao *= Double.parseDouble(numStr.trim());
                } catch (NumberFormatException ex) {
                    // Ignorar entradas inválidas
                }
            }
            System.out.println("Multiplicação: " + multiplicacao);
        });

        // Inserindo o botão de dividir
        JButton btnDividir = new JButton("Dividir");        
        btnDividir.setBounds(450, 60, 100, 30);
        form.add(btnDividir);
        btnDividir.addActionListener(e -> {
            String input = JtfNumeros.getText();
            String[] numerosStr = input.split("/");
            double divisao = 0;
            for (String numStr : numerosStr) {
                try {
                    divisao /= Double.parseDouble(numStr.trim());
                } catch (NumberFormatException ex) {
                    // Ignorar entradas inválidas
                }
            }
            System.out.println("Divisão: " + divisao);
        });

        // Inserindo o botão de limpar
        JButton btnLimpar = new JButton("CE");
        btnLimpar.setBounds(450, 100, 100, 30);
        form.add(btnLimpar);
        btnLimpar.addActionListener(e -> {
            JtfNumeros.setText("");
        });

        // Inserindo o botão de igual
        JButton btnIgual = new JButton("=");
        btnIgual.setBounds(450, 140, 100, 30);
        form.add(btnIgual);
        btnIgual.addActionListener(e -> {
            String input = JtfNumeros.getText();
            String[] numerosStr = input.split("=");
            double resultado = 0;
            for (String numStr : numerosStr) {
                try {
                    resultado = Double.parseDouble(numStr.trim());
                } catch (NumberFormatException ex) {
                    // Ignorar entradas inválidas
                }
            }
            System.out.println("Resultado: " + resultado);
        });

        form.setVisible(true);

    }
}

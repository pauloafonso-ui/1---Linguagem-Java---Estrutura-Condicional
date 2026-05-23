package EX4;
import javax.swing.JOptionPane;

public class Exercicio4 {
    public static void main(String[] args) {

        String firstNum = JOptionPane.showInputDialog("Insira um número:");
        String secNum = JOptionPane.showInputDialog("Insira o segundo número:");

        Double num1 = Double.parseDouble(firstNum);
        Double num2 = Double.parseDouble(secNum);
        Double resultado;

        String[] operacoes = {"+", "-", "*", "/"};

        int escolha = JOptionPane.showOptionDialog(null, "Qual operação você gostaria de realizar?", "Calculadora", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, operacoes, operacoes[0]);



        switch (escolha) {
            case 0: 
                resultado = num1 + num2;
                JOptionPane.showMessageDialog(null, "O resultado é: "+resultado);
                break;
                
            case 1: 
                resultado = num1 - num2;
                JOptionPane.showMessageDialog(null, "O resultado é: "+resultado);
                break;

            case 2: 
                resultado = num1 * num2;
                JOptionPane.showMessageDialog(null, "O resultado é: "+resultado);
                break;

            case 3: 
                resultado = num1 / num2;
                JOptionPane.showMessageDialog(null, "O resultado é: "+resultado);
                break;
                
            default: 
                JOptionPane.showMessageDialog(null, "Operação cancelada pelo usuário.", "Aviso", JOptionPane.WARNING_MESSAGE);
                break;
        }
    }
}

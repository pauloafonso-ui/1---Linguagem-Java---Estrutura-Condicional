package EX3;
import javax.swing.JOptionPane;

public class Exercicio3 {

    public static void main(String[] args){
        JOptionPane.showMessageDialog(null,"Bem vindo a calculadora de IMC","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);
        String pesocomponto = JOptionPane.showInputDialog(null,"Qual seu peso? Digite usando \".\"", "Ex: 72.5");
        String alturacm = JOptionPane.showInputDialog(null,"Qual a sua altura em cm? Digite usando \".\"", "Ex: 1.75");

        
        Double peso = Double.parseDouble(pesocomponto);
        Double altura = Double.parseDouble(alturacm);

        //Altura ao quadrado

        Double altura2 =  altura * altura;
        Double imc = peso / altura2;

        if(imc<16){
            JOptionPane.showMessageDialog(null,"Magreza grave","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);

        }else if(imc>16 && imc<17){
            JOptionPane.showMessageDialog(null,"Magreza moderada","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);

        }else if(imc>17 && imc<18.5){
            JOptionPane.showMessageDialog(null,"Magreza leve","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);

        }else if(imc>18.5 && imc<25){
            JOptionPane.showMessageDialog(null,"Saudável","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);

        }else if(imc>25 && imc<30){
            JOptionPane.showMessageDialog(null,"Sobrepeso","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);

        }else if(imc>30 && imc<35){
            JOptionPane.showMessageDialog(null,"Obesidade Grau I","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);

        }else if(imc>35 && imc<40){
            JOptionPane.showMessageDialog(null,"Obesidade Grau II (Severo)","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);
            
        }else if(imc==40 || imc>40){
            JOptionPane.showMessageDialog(null,"Obesidade Grau III (Mórbida)","Calculadora IMC",JOptionPane.INFORMATION_MESSAGE);

        }


    }
    
}

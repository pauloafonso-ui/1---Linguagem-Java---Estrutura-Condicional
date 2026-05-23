package EX1;
import javax.swing.JOptionPane;

public class Exercio1 {

	public static void main(String[] args) {

      JOptionPane.showMessageDialog(null, "Parábens você recebeu uma bonificação!");
		
		String nome = JOptionPane.showInputDialog(null,"Digite seu nome ");
      String ano = JOptionPane.showInputDialog(null, "Digite o ano que você entrou na empresa:");
      String salarioAtual = JOptionPane.showInputDialog("Salário que recebe atualmente:");
      
      int anoA = Integer.parseInt(ano);
      double salarioAntigo =Double.parseDouble(salarioAtual);

      int tempo = 2026 - anoA;
      
      double acrescimo5 = 0.05%2f*salarioAntigo;
      double acrescimo13 = 0.013%2f*salarioAntigo;

      if(tempo<5){
            double salarioNovo = salarioAntigo+acrescimo13;
           JOptionPane.showMessageDialog(null, "Ok " + nome + ", seu novo salário será no valor de: R$ " + salarioNovo);

      }else{
            double salarioNovo = salarioAntigo+acrescimo5;
            JOptionPane.showMessageDialog(null, "Ok " + nome + ", seu novo salário será no valor de: R$ " + salarioNovo);

      }
      		
		
	}

}
package EX5;

import javax.swing.JOptionPane;

public class Exercicio5 {
    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null, "Bem vindo ao restaurante do Paulin!\nVamos conhecer a opções do menu");

        String[] opcoes= {"Pizza", "Hamburger", "Salada", "Bebida"};

        int escolha = JOptionPane.showOptionDialog(null, "Qual você gostaria de ver?", "Cardápio", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);



        switch (escolha) {
            case 0: 
                
                JOptionPane.showMessageDialog(null, "Descrição: Tradicional pizza tamanho grande feita com massa artesanal de longa fermentação, aberta à mão. \nLeva molho de tomate caseiro, uma camada generosa de queijo muçarela derretido, rodelas de tomate fresco e um toque de orégano.\n" + //
                                        "\n" + //
                                        "Preço: R$ 58,00 ");
                break;
                
            case 1: 
                
                JOptionPane.showMessageDialog(null, "Descrição: Delicioso hambúrguer com blend de carne bovina grelhada no fogo, queijo derretido, alface fresca, \ntomate selecionado e molho especial da casa, tudo isso servido em um pão de brioche macio e levemente selado na manteiga.\n" + //
                                        "\n" + //
                                        "Preço: R$ 32,00");
                break;

            case 2: 
              
                JOptionPane.showMessageDialog(null, "Descrição: Mix de folhas verdes frescas (alface americana e romana) acompanhadas de tiras de frango grelhado, \ncroutons crocantes e queijo parmesão ralado na hora. Finalizada com o clássico molho Ceasar à base de iguarias e toque de limão.\n" + //
                                        "\n" + //
                                        "Preço: R$ 26,00 ");
                break;

            case 3: 
             
                JOptionPane.showMessageDialog(null, "Descrição: Bebida refrescante preparada na hora com frutas selecionadas da estação. Uma opção saudável, natural e \ngelada para acompanhar perfeitamente qualquer refeição do nosso menu. (Consulte os sabores do dia).\n" + //
                                        "\n" + //
                                        "Preço: R$ 9,00");
                break;
                
            default: 
                JOptionPane.showMessageDialog(null, "Operação cancelada pelo usuário.", "Aviso", JOptionPane.WARNING_MESSAGE);
                break;
        }
    }
    
}

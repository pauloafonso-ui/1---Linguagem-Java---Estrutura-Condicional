package EX2;

import java.util.Scanner;

public class Exercio2 {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        sc.useDelimiter("[\\s,]+");

        System.out.println("Olá, por favor insira os valores dos lados da fugura sequancialmente usando \"espaço\" ou \",\":");
        double ladoA = sc.nextDouble();
        double ladoB = sc.nextDouble();
        double ladoC = sc.nextDouble();

        double ladoAB= ladoA + ladoB;
        double ladoBC= ladoB + ladoC;
        double ladoAC= ladoA + ladoC;

        

        if(ladoAB>ladoC && ladoBC>ladoA && ladoAC>ladoB){

           if (ladoA == ladoB && ladoB == ladoC) {
                System.out.println("A figura é um triângulo equilátero!");
            } else if (ladoA == ladoB || ladoB == ladoC || ladoC == ladoA) {
                System.out.println("A figura é um triângulo isósceles!");
            } else {
                
                System.out.println("A figura é um triângulo escaleno!");
            }
        
            
            
        }else{
            System.out.println("A figura Não é um triangulo!");
        }

       sc.close();

        
        
    }
}
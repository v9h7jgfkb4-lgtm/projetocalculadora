package calculadoramedia;

import java.util.Scanner;

public class calculadoramedia {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Calculador de Média (2 Notas) ---");

        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        double media = (nota1 + nota2) / 2;

        System.out.printf("\nMédia: %.1f\n", media);

        if (media >= 7.0) {
            System.out.println("Status: APROVADO");
        } else {
            System.out.println("Status: EM RECUPERAÇÃO");
        }


    }

}
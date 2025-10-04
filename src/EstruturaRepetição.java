import java.util.Scanner;

public class EstruturaRepetição {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();


        System.out.println("Agora digite um número positivo:");
        int n = scanner.nextInt();


        System.out.println("Crescente de 0 até " + n + ":");
        for (int i = 0; i <= n; i++) {

            System.out.println(i);

        }

        System.out.println("Decrescente de " + n + " até 0: ");
        int i = n;
        while (i >= 0) {
            System.out.println(i);
            i--;
        }


    int tamanhoNome = nome.length();
    if (tamanhoNome > 6) {
        System.out.println("O nome tem mais de 6 letras. Exibindo " + n + " vezes:");
        for (int j = 0; j < n; j++) {
            System.out.println(nome);
        }
    } else {
        System.out.println("Nome tem 6 letras ou menos. Exibindo 1 vez:");
        System.out.println(nome);
    }

    scanner.close();


    }


}
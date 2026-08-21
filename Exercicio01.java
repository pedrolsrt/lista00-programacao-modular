import java.util.Scanner;

public class Exercicio01 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um numero inteiro: ");
        int x = teclado.nextInt();

        long fatorial = 1;

        for (int i = 1; i <= x; i++) {
            fatorial = fatorial * i;
        }

        System.out.println(x + "! = " + fatorial);

        teclado.close();
    }
}
import java.util.Scanner;

public class Exercicio02 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[3];

        System.out.print("Digite o valor de x: ");
        numeros[0] = teclado.nextInt();

        System.out.print("Digite o valor de y: ");
        numeros[1] = teclado.nextInt();

        System.out.print("Digite o valor de z: ");
        numeros[2] = teclado.nextInt();

        int x = numeros[0];
        int y = numeros[1];
        int z = numeros[2];

        int maior = numeros[0];
        int menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] > maior) {
                maior = numeros[i];
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("Maior numero: " + maior);
        System.out.println("Menor numero: " + menor);

        if (x >= y && x <= z) {
            System.out.println("x esta dentro do intervalo [y, z].");
        } else {
            System.out.println("x esta fora do intervalo [y, z].");
        }

        if (y != 0 && z != 0 && x % y == 0 && x % z == 0) {
            System.out.println("x e divisivel por y e por z.");
        } else {
            System.out.println("x nao e divisivel por y e por z.");
        }

        teclado.close();
    }
}
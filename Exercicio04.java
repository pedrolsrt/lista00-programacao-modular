import java.util.Scanner;

public class Exercicio04 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o tamanho do vetor X: ");
        int n = teclado.nextInt();

        System.out.print("Digite o tamanho do vetor Y: ");
        int m = teclado.nextInt();

        int[] x = new int[n];
        int[] y = new int[m];
        int[] z = new int[n + m];

        System.out.println("Digite os elementos de X:");

        for (int i = 0; i < n; i++) {
            x[i] = teclado.nextInt();
        }

        System.out.println("Digite os elementos de Y:");

        for (int i = 0; i < m; i++) {
            y[i] = teclado.nextInt();
        }

        int tamanhoZ = 0;

        for (int i = 0; i < n; i++) {

            boolean existe = false;

            for (int j = 0; j < tamanhoZ; j++) {

                if (x[i] == z[j]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                z[tamanhoZ] = x[i];
                tamanhoZ++;
            }
        }

        for (int i = 0; i < m; i++) {

            boolean existe = false;

            for (int j = 0; j < tamanhoZ; j++) {

                if (y[i] == z[j]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                z[tamanhoZ] = y[i];
                tamanhoZ++;
            }
        }

        System.out.println("Vetor uniao:");

        for (int i = 0; i < tamanhoZ; i++) {
            System.out.print(z[i] + " ");
        }

        teclado.close();
    }
}
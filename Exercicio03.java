import java.util.Scanner;

public class Exercicio03 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a quantidade de alunos: ");
        int n = teclado.nextInt();

        int[] programacaoModular = new int[n];
        int[] calculo = new int[n];

        System.out.println("Digite as matriculas de Programacao Modular:");

        for (int i = 0; i < n; i++) {
            programacaoModular[i] = teclado.nextInt();
        }

        System.out.println("Digite as matriculas de Calculo:");

        for (int i = 0; i < n; i++) {
            calculo[i] = teclado.nextInt();
        }

        System.out.println("Matriculas presentes nas duas disciplinas:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (programacaoModular[i] == calculo[j]) {
                    System.out.println(programacaoModular[i]);
                    break;
                }
            }
        }

        teclado.close();
    }
}
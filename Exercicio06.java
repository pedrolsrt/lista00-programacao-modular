import java.util.Scanner;

public class Exercicio06 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        char[] gabarito = new char[8];
        int aprovados = 0;

        System.out.println("Digite o gabarito da prova:");

        for (int i = 0; i < 8; i++) {
            System.out.print("Questao " + (i + 1) + ": ");
            gabarito[i] = teclado.next().charAt(0);
        }

        for (int aluno = 0; aluno < 10; aluno++) {

            System.out.print("\nDigite o numero do aluno: ");
            int numeroAluno = teclado.nextInt();

            int nota = 0;

            System.out.println("Digite as 8 respostas do aluno:");

            for (int i = 0; i < 8; i++) {

                System.out.print("Questao " + (i + 1) + ": ");
                char resposta = teclado.next().charAt(0);

                if (resposta == gabarito[i]) {
                    nota++;
                }
            }

            System.out.println("Aluno: " + numeroAluno);
            System.out.println("Nota: " + nota);

            if (nota >= 6) {
                aprovados++;
            }
        }

        double porcentagemAprovacao = aprovados * 100.0 / 10;

        System.out.printf(
                "%nPorcentagem de aprovacao: %.2f%%%n",
                porcentagemAprovacao
        );

        teclado.close();
    }
}
import java.util.Scanner;

public class Exercicio05 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int maiorIdade = 0;
        int menorIdade = 0;
        int quantidadeMulheres = 0;
        int quantidadeHabitantes = 0;

        while (true) {

            System.out.print("Digite a idade (-1 para encerrar): ");
            int idade = teclado.nextInt();

            if (idade == -1) {
                break;
            }

            System.out.print("Sexo (M/F): ");
            char sexo = teclado.next().charAt(0);

            System.out.print("Olhos (A = azuis, V = verdes, C = castanhos): ");
            char olhos = teclado.next().charAt(0);

            System.out.print("Cabelos (L = louros, C = castanhos, P = pretos): ");
            char cabelos = teclado.next().charAt(0);

            if (quantidadeHabitantes == 0) {
                maiorIdade = idade;
                menorIdade = idade;
            }

            if (idade > maiorIdade) {
                maiorIdade = idade;
            }

            if (idade < menorIdade) {
                menorIdade = idade;
            }

            if ((sexo == 'F' || sexo == 'f')
                    && idade >= 18
                    && idade <= 35
                    && (olhos == 'V' || olhos == 'v')
                    && (cabelos == 'L' || cabelos == 'l')) {

                quantidadeMulheres++;
            }

            quantidadeHabitantes++;
        }

        if (quantidadeHabitantes > 0) {

            System.out.println("Maior idade: " + maiorIdade);
            System.out.println("Menor idade: " + menorIdade);
            System.out.println("Quantidade de mulheres que atendem aos criterios: "
                    + quantidadeMulheres);

        } else {

            System.out.println("Nenhum habitante informado.");
        }

        teclado.close();
    }
}
import java.util.Scanner;

public class Exercicio08 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double[] precos = new double[10];
        int[] quantidades = new int[10];

        for (int i = 0; i < 10; i++) {

            System.out.println("\nObjeto " + (i + 1));

            System.out.print("Valor unitario: R$ ");
            precos[i] = teclado.nextDouble();

            System.out.print("Quantidade vendida: ");
            quantidades[i] = teclado.nextInt();
        }

        double totalVendas = 0;

        System.out.println("\nRELATORIO");

        for (int i = 0; i < 10; i++) {

            double totalObjeto = precos[i] * quantidades[i];

            totalVendas += totalObjeto;

            System.out.printf(
                    "Objeto %d - Quantidade: %d - Valor unitario: R$ %.2f - Total: R$ %.2f%n",
                    i + 1,
                    quantidades[i],
                    precos[i],
                    totalObjeto
            );
        }

        double comissao = totalVendas * 0.05;
        double salarioFinal = 545.00 + comissao;

        int maisVendido = 0;

        for (int i = 1; i < 10; i++) {

            if (quantidades[i] > quantidades[maisVendido]) {
                maisVendido = i;
            }
        }

        System.out.printf(
                "%nValor geral das vendas: R$ %.2f%n",
                totalVendas
        );

        System.out.printf(
                "Comissao do vendedor: R$ %.2f%n",
                comissao
        );

        System.out.printf(
                "Salario final do vendedor: R$ %.2f%n",
                salarioFinal
        );

        System.out.printf(
                "Valor do objeto mais vendido: R$ %.2f%n",
                precos[maisVendido]
        );

        System.out.println(
                "Posicao no vetor: " + maisVendido
        );

        teclado.close();
    }
}
import java.util.Scanner;

public class Exercicio10 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double[][] vendas = new double[12][4];

        String[] meses = {
                "Janeiro", "Fevereiro", "Marco", "Abril",
                "Maio", "Junho", "Julho", "Agosto",
                "Setembro", "Outubro", "Novembro", "Dezembro"
        };

        for (int mes = 0; mes < 12; mes++) {

            System.out.println("\n" + meses[mes]);

            for (int semana = 0; semana < 4; semana++) {

                System.out.print(
                        "Venda da semana " + (semana + 1) + ": R$ "
                );

                vendas[mes][semana] = teclado.nextDouble();
            }
        }

        System.out.println("\nTOTAL VENDIDO POR MES");

        for (int mes = 0; mes < 12; mes++) {

            double totalMes = 0;

            for (int semana = 0; semana < 4; semana++) {
                totalMes += vendas[mes][semana];
            }

            System.out.printf(
                    "%s: R$ %.2f%n",
                    meses[mes],
                    totalMes
            );
        }

        System.out.println("\nTOTAL VENDIDO POR SEMANA");

        for (int semana = 0; semana < 4; semana++) {

            double totalSemana = 0;

            for (int mes = 0; mes < 12; mes++) {
                totalSemana += vendas[mes][semana];
            }

            System.out.printf(
                    "Semana %d: R$ %.2f%n",
                    semana + 1,
                    totalSemana
            );
        }

        double totalAno = 0;

        for (int mes = 0; mes < 12; mes++) {

            for (int semana = 0; semana < 4; semana++) {
                totalAno += vendas[mes][semana];
            }
        }

        System.out.printf(
                "%nTotal vendido pela loja no ano: R$ %.2f%n",
                totalAno
        );

        teclado.close();
    }
}
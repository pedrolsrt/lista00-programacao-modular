import java.util.Scanner;

public class Exercicio07 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] meses = {
                "Janeiro", "Fevereiro", "Marco", "Abril",
                "Maio", "Junho", "Julho", "Agosto",
                "Setembro", "Outubro", "Novembro", "Dezembro"
        };

        double[] temperaturas = new double[12];

        for (int i = 0; i < 12; i++) {

            System.out.print(
                    "Digite a temperatura media de " + meses[i] + ": "
            );

            temperaturas[i] = teclado.nextDouble();
        }

        double maior = temperaturas[0];
        double menor = temperaturas[0];

        int mesMaior = 0;
        int mesMenor = 0;

        for (int i = 1; i < 12; i++) {

            if (temperaturas[i] > maior) {
                maior = temperaturas[i];
                mesMaior = i;
            }

            if (temperaturas[i] < menor) {
                menor = temperaturas[i];
                mesMenor = i;
            }
        }

        System.out.println(
                "Maior temperatura: " + maior +
                " - " + meses[mesMaior]
        );

        System.out.println(
                "Menor temperatura: " + menor +
                " - " + meses[mesMenor]
        );

        teclado.close();
    }
}
import java.util.Scanner;

public class DesafioMataMata {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        char[] vencedores = new char[16];

        for (int jogo = 1; jogo <= 15; jogo++) {

            int golsEsquerda = teclado.nextInt();
            int golsDireita = teclado.nextInt();

            char equipeEsquerda;
            char equipeDireita;

            if (jogo <= 8) {

                equipeEsquerda = (char) ('A' + (jogo - 1) * 2);
                equipeDireita = (char) (equipeEsquerda + 1);

            } else {

                int jogoAnterior = 2 * jogo - 17;

                equipeEsquerda = vencedores[jogoAnterior];
                equipeDireita = vencedores[jogoAnterior + 1];
            }

            if (golsEsquerda > golsDireita) {
                vencedores[jogo] = equipeEsquerda;
            } else {
                vencedores[jogo] = equipeDireita;
            }
        }

        System.out.println(vencedores[15]);

        teclado.close();
    }
}
import java.util.Random;
import java.util.Scanner;

public class ADO3 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int linhas;
        int colunas;
        int bombas;

        do {
            System.out.print("\nDigite o número de linhas (mínimo 2): ");
            linhas = entrada.nextInt();

            System.out.print("\nDigite o número de colunas (mínimo 2): ");
            colunas = entrada.nextInt();

        } while (linhas < 2 || colunas < 2);

        int totalCelulas = linhas * colunas;

        do {
            System.out.print("\nDigite a quantidade de bombas: ");
            bombas = entrada.nextInt();

        } while (bombas <= 0 || bombas >= totalCelulas);

        int[][] campo = new int[linhas][colunas];

        char[][] visivel = new char[linhas][colunas];

        // Preenche o tabuleiro visível
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                visivel[i][j] = '_';
            }
        }

        distribuirBombas(campo, bombas);

        int pontos = 0;
        int pontuacaoMaxima = totalCelulas - bombas;

        boolean gameOver = false;

        while (!gameOver && pontos < pontuacaoMaxima) {

            imprimirMatriz(visivel);

            System.out.print("\nEscolha a linha: ");
            int linha = entrada.nextInt();

            System.out.print("\nEscolha a coluna: ");
            int coluna = entrada.nextInt();

            // Validação
            if (linha < 0 || linha >= linhas ||
                coluna < 0 || coluna >= colunas) {

                System.out.println("\nPosição inválida!");
                continue;
            }

            // Verifica se já foi escolhida
            if (visivel[linha][coluna] == 'x') {

                System.out.println("\nEssa posição já foi escolhida!");
                continue;
            }

            // Verifica bomba
            if (campo[linha][coluna] == -1) {

                visivel[linha][coluna] = 'b';
                gameOver = true;

            } else {

                visivel[linha][coluna] = 'x';
                pontos++;

                if (haBombaAoRedor(campo, linha, coluna)) {
                    System.out.println("Cuidado: bomba próxima!");
                }
            }
        }

        imprimirMatriz(visivel);

        if (pontos == pontuacaoMaxima) {
            System.out.println("Parabéns, você ganhou o jogo!");
        } else {
            System.out.println("Game Over!");
        }

        System.out.println("Pontuação: " + pontos);

        entrada.close();
    }

    public static void imprimirMatriz(char[][] visivel) {

        for (int i = 0; i < visivel.length; i++) {

            System.out.print("[ ");

            for (int j = 0; j < visivel[i].length; j++) {
                System.out.print(visivel[i][j] + " ");
            }

            System.out.println("]");
        }

        System.out.println();
    }

    public static boolean haBombaAoRedor(int[][] campo, int linha, int coluna) {

        int linhas = campo.length;
        int colunas = campo[0].length;

        for (int i = linha - 1; i <= linha + 1; i++) {

            for (int j = coluna - 1; j <= coluna + 1; j++) {

                if (i >= 0 && i < linhas &&
                    j >= 0 && j < colunas) {

                    if (campo[i][j] == -1) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static void distribuirBombas(int[][] campo, int qtdBombas) {

        Random random = new Random();

        int bombasColocadas = 0;

        while (bombasColocadas < qtdBombas) {

            int linha = random.nextInt(campo.length);
            int coluna = random.nextInt(campo[0].length);

            if (campo[linha][coluna] != -1) {

                campo[linha][coluna] = -1;
                bombasColocadas++;
            }
        }
    }
}
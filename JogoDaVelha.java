import java.util.Scanner;

public class JogoDaVelha {
  private static final char[][] tabuleiro = new char[3][3];
  private static char jogadorAtual = 'X';

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    inicializarTabuleiro();
    boolean jogoAtivo = true;

    System.out.println("=== JOGO DA VELHA ===");

    while (jogoAtivo) {
      exibirTabuleiro();
      System.out.println("Jogador '" + jogadorAtual + "', é a sua vez.");

      int linha, coluna;
      while (true) {
        System.out.print("Digite a linha (0, 1 ou 2): ");
        linha = scanner.nextInt();
        System.out.print("Digite a coluna (0, 1 ou 2): ");
        coluna = scanner.nextInt();

        if (linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3 && tabuleiro[linha][coluna] == ' ') {
          tabuleiro[linha][coluna] = jogadorAtual;
          break;
        } else {
          System.out.println("Jogada inválida! Tente uma posição vazia dentro dos limites.");
        }
      }

      if (verificarVencedor()) {
        exibirTabuleiro();
        System.out.println("Parabéns! O jogador '" + jogadorAtual + "' venceu! 🎉");
        jogoAtivo = false;
      } else if (tabuleiroCheio()) {
        exibirTabuleiro();
        System.out.println("Deu Velha! Empate. 🤝");
        jogoAtivo = false;
      } else {

        jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
      }
    }
    scanner.close();
  }

  private static void inicializarTabuleiro() {
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        tabuleiro[i][j] = ' ';
      }
    }
  }

  private static void exibirTabuleiro() {
    System.out.println("\n-------------");
    for (int i = 0; i < 3; i++) {
      System.out.print("| ");
      for (int j = 0; j < 3; j++) {
        System.out.print(tabuleiro[i][j] + " | ");
      }
      System.out.println("\n-------------");
    }
  }

  private static boolean verificarVencedor() {

    for (int i = 0; i < 3; i++) {
      if (tabuleiro[i][0] == jogadorAtual && tabuleiro[i][1] == jogadorAtual && tabuleiro[i][2] == jogadorAtual)
        return true;
      if (tabuleiro[0][i] == jogadorAtual && tabuleiro[1][i] == jogadorAtual && tabuleiro[2][i] == jogadorAtual)
        return true;
    }
    // Diagonais
    if (tabuleiro[0][0] == jogadorAtual && tabuleiro[1][1] == jogadorAtual && tabuleiro[2][2] == jogadorAtual)
      return true;
    if (tabuleiro[0][2] == jogadorAtual && tabuleiro[1][1] == jogadorAtual && tabuleiro[2][0] == jogadorAtual)
      return true;

    return false;
  }

  private static boolean tabuleiroCheio() {
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        if (tabuleiro[i][j] == ' ') {
          return false;
        }
      }
    }
    return true;
  }
}
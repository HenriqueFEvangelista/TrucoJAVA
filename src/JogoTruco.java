import java.util.Scanner;

public class JogoTruco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Baralho baralho = new Baralho();
        Jogador jogador1 = new Jogador("Você");
        Jogador jogador2 = new Jogador("Oponente");

        // Distribui 3 cartas para cada jogador
        for (int i = 0; i < 3; i++) {
            jogador1.receberCarta(baralho.puxarCarta());
            jogador2.receberCarta(baralho.puxarCarta());
        }

        int pontosJogador1 = 0;
        int pontosJogador2 = 0;
        int rodadaAtual = 1;
        int pontosDaRodada = 1;

        while (pontosJogador1 < 2 && pontosJogador2 < 2) {
            System.out.println("\n--- RODADA " + rodadaAtual + " ---");
            System.out.println("Pontos da rodada: " + pontosDaRodada);

            System.out.println("\nSua mão:");
            jogador1.mostrarMao();

            // Pergunta se quer pedir truco
            System.out.print("\nDeseja pedir truco? (s/n): ");
            String pedirTruco = scanner.nextLine();
            if (pedirTruco.equalsIgnoreCase("s")) {
                System.out.println("Você pediu TRUCO!");
                System.out.println("Oponente está pensando...");
                boolean aceitou = Math.random() < 0.6; // 60% de chance de aceitar

                if (aceitou) {
                    pontosDaRodada = 3;
                    System.out.println("Oponente aceitou o truco!");
                } else {
                    System.out.println("Oponente correu! Você ganha " + pontosDaRodada + " pontos!");
                    pontosJogador1 += pontosDaRodada;
                    break;
                }
            }

            // Jogador escolhe uma carta
            System.out.print("\nEscolha a carta para jogar (0, 1 ou 2): ");
            int escolha = Integer.parseInt(scanner.nextLine());
            Carta carta1 = jogador1.jogarCarta(escolha);

            // Oponente joga automaticamente a carta mais forte
            Carta carta2;

            // Estratégia do bot
            if (rodadaAtual == 1) {
                carta2 = jogador2.jogarCartaMaisFraca(); // joga carta fraca na primeira
            } else {
                carta2 = jogador2.jogarCartaMaisForte(); // Joga a mais forte depois
            }

            System.out.println("\nVocê jogou: " + carta1);
            System.out.println("Oponente jogou: " + carta2);

            if (carta1.getForca() > carta2.getForca()) {
                System.out.println("Você ganhou a rodada!");
                pontosJogador1 += pontosDaRodada;
            } else if (carta1.getForca() < carta2.getForca()) {
                System.out.println("Oponente ganhou a rodada!");
                pontosJogador2 += pontosDaRodada;
            } else {
                System.out.println("Rodada empatada!");
                // não soma pontos em empate
            }

            rodadaAtual++;
        }

        // Resultado final
        System.out.println("\n=== FIM DO JOGO ===");
        System.out.println("Você: " + pontosJogador1 + " ponto(s)");
        System.out.println("Oponente: " + pontosJogador2 + " ponto(s)");

        if (pontosJogador1 > pontosJogador2) {
            System.out.println("🏆 Você venceu!");
        } else if (pontosJogador2 > pontosJogador1) {
            System.out.println("😢 Você perdeu!");
        } else {
            System.out.println("⚔️ Empate total!");
        }

        scanner.close();
    }
}

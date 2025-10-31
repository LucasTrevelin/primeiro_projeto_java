import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        System.out.println("Bem vindo ao jogo de adivinhação!");
        System.out.println("Eu tenho um número em mente e você tem 5 tentativas para adivinhar o número. Boa sorte!");

        Scanner leitura = new Scanner(System.in);
        int tentativasMax = 5;
        int tentativas = 0;
        int numeroPensado = new Random().nextInt(100);
        int inputTentantiva = 0;
        while (tentativas <= 5){
            System.out.println("Digite um numero de 0 a 100 para tentar adivinhar:");
            inputTentantiva = leitura.nextInt();
            if (inputTentantiva == numeroPensado){
                System.out.println("Parabéns, você adivinhou, o número era: " + inputTentantiva );
                break;
            } else {
                System.out.println("Wrong! Tente novamente...");
                tentativas++;
            }
        }
        System.out.println("GAME OVER, pra você não dormir curioso o número era: " + numeroPensado);
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int respostasSim = 0;

        System.out.println("Responda as perguntas com 'sim' ou 'não'.");

        System.out.print("Telefonou para a vítima? ");
        if (sc.nextLine().trim().equalsIgnoreCase("sim")) respostasSim++;

        System.out.print("Esteve no local do crime? ");
        if (sc.nextLine().trim().equalsIgnoreCase("sim")) respostasSim++;

        System.out.print("Mora perto da vítima? ");
        if (sc.nextLine().trim().equalsIgnoreCase("sim")) respostasSim++;

        System.out.print("Devia para a vítima? ");
        if (sc.nextLine().trim().equalsIgnoreCase("sim")) respostasSim++;

        System.out.print("Já trabalhou com a vítima? ");
        if (sc.nextLine().trim().equalsIgnoreCase("sim")) respostasSim++;

        System.out.println();

        if (respostasSim == 2) {
            System.out.println("Classificação: Suspeita");
        } else if (respostasSim >= 3 && respostasSim <= 4) {
            System.out.println("Classificação: Cúmplice");
        } else if (respostasSim == 5) {
            System.out.println("Classificação: Assassino");
        } else {
            System.out.println("Classificação: Inocente");
        }
    }
}

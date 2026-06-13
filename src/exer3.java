import java.util.Scanner;

public class exer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] n = new int[5];

        for (int i = 0; i < n.length; i++) {
            System.out.println("Informe o " + (i + 1) + "° valor: ");
            n[i] = sc.nextInt();
        }

        System.out.print("Os números primos do vetor informado são: ");


        for (int i = 0; i < n.length; i++) {
            int numeroAtual = n[i];
            int divisores = 0;


            for (int j = 1; j <= numeroAtual; j++) {
                if (numeroAtual % j == 0) {
                    divisores++;
                }
            }


            if (divisores == 2) {
                System.out.print(numeroAtual + "  ");
            }
        }

        sc.close();
    }
}
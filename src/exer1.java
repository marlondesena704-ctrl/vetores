import java.util.Scanner;

public class exer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int posicaoMaior = 0;
        int[] n = new int[8];

        for (int i = 0; i < n.length; i++) {
            System.out.println("Informe o " + (i+1) + "° número: ");
            n[i]= sc.nextInt();

        }
        int maior = n[0];
        for(int i=1; i< n.length;i++){
            if(n[i]>maior){
                maior=n[i];
                posicaoMaior=i;
            }
        }
        System.out.println("O maior valor do vetor informado é: " + maior);
        System.out.println("Sua posição no índice é a " + posicaoMaior + " do vetor.");
        sc.close();
    }
}

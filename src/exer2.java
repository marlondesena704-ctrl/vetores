import java.util.Scanner;

public class exer2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int somaValor = 0;
        int[] n = new int[10];

        for(int i = 0; i< n.length; i++){
            System.out.println("Informe o " + (i+1) + "° valor: ");
            n[i]= sc.nextInt();
            somaValor+=n[i];
        }
        System.out.println("A soma dos valores informados é: " + somaValor);
        sc.close();
    }
}

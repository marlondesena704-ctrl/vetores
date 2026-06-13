import java.util.Scanner;

public class exer6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int par = 1;
        int somaImpar = 0;

        int[] vetor = new int[10];

        for (int i = 0; i < vetor.length; i++){
            System.out.println("Digite o " + (i+1) + "° número: ");
            vetor[i]= sc.nextInt();
        }
        for(int numero : vetor){
            if(numero%2==0){
                par*=numero;
            }else{
                somaImpar+=numero;
            }
        }
        System.out.println("Multiplicação dos elementos pares: " + par);
        System.out.println("Soma dos elementos ímpares: " + somaImpar);

    }
}

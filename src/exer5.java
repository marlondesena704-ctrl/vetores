import java.util.Scanner;

public class exer5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] vetor = new int[5];

        for(int i=0; i< vetor.length; i++){
            System.out.println("Digite o " + (i+1) + "° número: ");
            vetor[i]= sc.nextInt();

        }
        System.out.println("\n-----NÚMEROS DO VETOR----- ");
        for(int numero:vetor){
            System.out.println(numero);
        }
        System.out.println("\n-----NÚMEROS DO VETOR INVERTIDOS----- ");

        for(int i = vetor.length-1; i>=0;i--){
            System.out.println(vetor[i]);
        }
        sc.close();


    }
}

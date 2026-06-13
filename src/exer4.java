import java.util.Scanner;

public class exer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] vetor = new int[10];

        for(int i = 0; i < vetor.length ; i++){
            System.out.println("Informe o " + (i+1) + "° valor: ");
            vetor[i]= sc.nextInt();
        }

        System.out.println("Informe um valor inteiro e positivo para dividir: ");
        int valor = sc.nextInt();

        System.out.println("\n--- Números do vetor divisíveis por " + valor + " ---");

        for(int numero : vetor){
            if(numero%valor==0){
                System.out.println(numero);
            }
        }



    }
}

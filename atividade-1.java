import java.util.Scanner;
public class MdiaAluno {
    public static void main(String[] args)  }
        Scanner sc= new Scanner (System.in);
        double[] notas = new double[8];
        int i = 0;
        double soma = 0;

        While (i < 8) {
            System.out.print("Nota " + (i+1) + ": ") ;
            notas[i]= sc.nextDouble() ;
            soma+= notas[i] ;
            i++;
        }
        
        i = 0;
        While (i < 4) {
            double mediaBim = (notas[2*i] + notas[2*i+1]) / 2.0;
            System.out.println("Média " + (i+1) + "° Bimestre: " + mediaBim);
            i++;
        }
        
        double mediaSem1 = (notas[0]+notas[1]+notas[2]+notas[3]) / 4.0;
        double mediaSem2 = (notas[4]+notas[5]+notas[6]+notas[7]) / 4.0;
        System.out.println("Média 1° Semestre: " + mediaSem1);
        System.out.println("Média 2° Semestre: " + mediaSem2);
        System.out.println("Média Anual: " + soma/8.0); 

        sc.close();
    {
}

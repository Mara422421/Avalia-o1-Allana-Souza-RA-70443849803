import java.util.Scanner;
public class Avaliacao1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe a primeira nota do 1º bimestre: ");
        double primeiraNota = entrada.nextDouble();
        System.out.print("Informe a segunda nota do 1º bimestre: ");
        double segundaNota = entrada.nextDouble();
        double primeiroBimestre = (segundaNota + primeiraNota) /2;


        System.out.print("Informe a primeira nota do 2º bimestre: ");
        double primeiraNota1 = entrada.nextDouble();
        System.out.print("Informe a segunda nota do 2º bimestre: ");
        double segundaNota1 = entrada.nextDouble();
        double segundoBimestre = (segundaNota1 + primeiraNota1) /2;


        System.out.print("Informe a primeira nota do 3º bimestre: ");
        double primeiraNota2 = entrada.nextDouble();
        System.out.print("Informe a segunda nota do 3º bimestre: ");
        double segundaNota2 = entrada.nextDouble();
        double terceiroBimestre2 = (segundaNota2 + primeiraNota2) /2;


        System.out.print("Informe a primeira nota do 4º bimestre: ");
        double primeiraNota3 = entrada.nextDouble();
        System.out.print("Informe a segunda nota do 4º bimestre: ");
        double segundaNota3 = entrada.nextDouble();
        double quartoBimestre = (segundaNota3 + primeiraNota3) /2;


        System.out.print("\n1° Bimestre: " + primeiroBimestre);
        System.out.print("\n2º Bimestre: " + segundoBimestre);
        double primeiroSemestre = (segundoBimestre + primeiroBimestre) /2;
        System.out.print("\n1° Semestre: " + primeiroSemestre);
        System.out.println("\n------------------");
        System.out.print("3° Bimestre: " + terceiroBimestre2);
        System.out.print("\n4° Bimestre: " + quartoBimestre);
        double segundoSemestre = (terceiroBimestre2 + quartoBimestre) /2;
        System.out.print("\n2° Semestre: " + segundoSemestre);
        System.out.println("\n------------------");
        double mediaFinal = (segundoSemestre + primeiroSemestre) /2;
        System.out.print("Média Final: " + mediaFinal);
    }
}

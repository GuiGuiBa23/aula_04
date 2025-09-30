import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Professor p = new Professor();

        Aluno a1 = new Aluno("João", 123);
        Aluno a2 = new Aluno ("Ana");
        Aluno a3= new Aluno("João", 123);


        System.out.println("Digite nota 1");
        a1.setNota1(input.nextDouble());

        System.out.println("Digite nota 2");
        a1.setNota2(input.nextDouble());


        System.out.println("Digite seu salário: ");
        p.setSalario(input.nextDouble());







    }
}
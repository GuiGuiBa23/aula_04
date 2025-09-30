import java.util.Scanner;
public class Principal {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    _Pessoa p = new _Pessoa();

        System.out.println("Digite sua idade");
        p.setIdade(sc.nextInt());
        System.out.println("idade:"+p.getIdade());
    }
}

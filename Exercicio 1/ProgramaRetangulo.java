import java.util.Locale;
import java.util.Scanner;

public class ProgramaRetangulo{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
          Scanner sc = new Scanner(System.in);

        Retangulo r = new Retangulo();

        System.out.println("Informe a altura e a largura do retangulo:");
           r.altura = sc.nextDouble();
             r.largura = sc.nextDouble();

        System.out.printf("AREA = %.2f%n", r.area());
           System.out.printf("PERIMETRO = %.2f%n", r.perimetro());
              System.out.printf("DIAGONAL = %.2f%n", r.diagonal());

        sc.close();
    }
}

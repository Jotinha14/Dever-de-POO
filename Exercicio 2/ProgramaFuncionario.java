import java.util.Locale;
import java.util.Scanner;

public class ProgramaFuncionario{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
           Scanner sc = new Scanner(System.in);

Funcionario f = new Funcionario();
    
    System.out.print("Nome: ");
        f.nome = sc.nextLine();

    System.out.print("Salario Bruto: ");
        f.salarioBruto = sc.nextDouble();

    System.out.print("Imposto: ");
        f.imposto = sc.nextDouble();

    System.out.println();
        System.out.println("Funcionario: " + f);

    System.out.print("Percentual de aumento do salario? ");
        double porcentagem = sc.nextDouble();
        f.aumentarSalario(porcentagem);

    System.out.println();
        System.out.println("Salario com aumento: " + f);

        sc.close();
    }
}
